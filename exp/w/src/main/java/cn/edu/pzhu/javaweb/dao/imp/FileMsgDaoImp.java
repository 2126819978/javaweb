package cn.edu.pzhu.javaweb.dao.imp;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import cn.edu.pzhu.javaweb.dao.FileMsgDao;
import cn.edu.pzhu.javaweb.pojo.FileMsg;
import cn.edu.pzhu.javaweb.util.DruidUtils;

public class FileMsgDaoImp implements FileMsgDao {
    private JdbcTemplate template = new JdbcTemplate(DruidUtils.getDataSource());

    // --- 核心修改：增加了 sortOrder 参数 ---
    public List<FileMsg> selectByCondition(String username, String keyword, String classification, String sortField, String sortOrder, int num, int start) {
        StringBuilder sql = new StringBuilder("select * from filemsg where 1=1 ");
        List<Object> params = new ArrayList<>();

        // 1. 筛选条件
        if (username != null && !username.isEmpty()) {
            sql.append(" and username = ? ");
            params.add(username);
        }
        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" and filename like ? ");
            params.add("%" + keyword + "%");
        }
        if (classification != null && !classification.isEmpty() && !classification.equals("全部")) {
            sql.append(" and classification = ? ");
            params.add(classification);
        }
        
        // 2. 排序逻辑 (安全拼接 SQL)
        String orderByClause = " order by releasedate desc "; // 默认排序
        
        if (sortField != null && !sortField.isEmpty()) {
            // 确定排序方向 (防止 SQL 注入)
            String direction = "ASC".equalsIgnoreCase(sortOrder) ? "ASC" : "DESC";
            
            // 字段映射与中文排序优化
            switch (sortField) {
                case "username":
                    // convert(...) using gbk 用于让中文按拼音排序
                    orderByClause = " order by convert(username using gbk) " + direction;
                    break;
                case "filename":
                    orderByClause = " order by convert(filename using gbk) " + direction;
                    break;
                case "classification":
                    orderByClause = " order by convert(classification using gbk) " + direction;
                    break;
                case "releasedate":
                    orderByClause = " order by releasedate " + direction;
                    break;
                case "rating":
                    orderByClause = " order by rating " + direction;
                    break;
                default:
                    orderByClause = " order by releasedate desc ";
            }
        }
        sql.append(orderByClause);

        // 3. 分页
        sql.append(" limit ? offset ? ");
        params.add(num);
        params.add(start);

        try {
            return template.query(sql.toString(), new BeanPropertyRowMapper<>(FileMsg.class), params.toArray());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 计数方法保持不变
    public int countByCondition(String username, String keyword, String classification) {
        StringBuilder sql = new StringBuilder("select count(*) from filemsg where 1=1 ");
        List<Object> params = new ArrayList<>();

        if (username != null && !username.isEmpty()) {
            sql.append(" and username = ? ");
            params.add(username);
        }
        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" and filename like ? ");
            params.add("%" + keyword + "%");
        }
        if (classification != null && !classification.isEmpty() && !classification.equals("全部")) {
            sql.append(" and classification = ? ");
            params.add(classification);
        }

        try {
            return template.queryForObject(sql.toString(), Integer.class, params.toArray());
        } catch (Exception e) {
            return 0;
        }
    }

    // 其他原有方法保持不变或留空
    @Override public int insert(FileMsg entity) { 
        String sql = "insert into filemsg (username, filename, classification, filepath, releasedate, rating, description) values(?,?,?,?,?,?,?)";
        return template.update(sql, entity.getUsername(), entity.getFilename(), entity.getClassification(), entity.getFilepath(), entity.getReleasedate(), entity.getRating(), entity.getDescription());
    }
    @Override public void deleteById(Integer id) { template.update("delete from filemsg where fileid = ?", id); }
    @Override public void update(FileMsg entity) { template.update("update filemsg set filename=?, classification=?, description=?, rating=? where fileid=?", entity.getFilename(), entity.getClassification(), entity.getDescription(), entity.getRating(), entity.getFileid()); }
    @Override public FileMsg selectById(Integer id) { try { return template.queryForObject("select * from filemsg where fileid = ?", new BeanPropertyRowMapper<>(FileMsg.class), id); } catch (Exception e) { return null; } }
    @Override public int insert(FileMsg entity, Connection con) { return 0; }
    @Override public List<FileMsg> selectAll() { return null; }
    @Override public List<FileMsg> selectByRange(int num, int start) { return null; }
    
    // 兼容接口的空方法实现 (如果你的接口里没有定义这些新方法，请忽略或在接口里加上)
    public List<FileMsg> selectBySearch(String keyword, int num, int start) { return null; }
    public int selectCountBySearch(String keyword) { return 0; }
}