package cn.edu.pzhu.javaweb.dao.imp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import cn.edu.pzhu.javaweb.dao.UserinfoDao;
import cn.edu.pzhu.javaweb.pojo.Userinfo;
import cn.edu.pzhu.javaweb.util.DBUtils;

public class UserinfoDaoImp implements UserinfoDao {

    /**
     * 带事务的插入（服务层注册功能用，外部传入事务连接）
     */
    @Override
    public int insert(Userinfo entity, Connection con) {
        if (entity == null || entity.getUsername() == null || entity.getUsername().isEmpty()) {
            throw new IllegalArgumentException("用户详情的用户名不能为空");
        }

        PreparedStatement pstm = null;
        try {
            // 明确字段顺序，避免表结构变更影响
            String sql = "insert into userinfo (username, email, gender, type) values (?, ?, ?, ?)";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, entity.getUsername());
            pstm.setString(2, entity.getEmail());
            pstm.setInt(3, entity.getGender() != null ? entity.getGender() : 0); // 0=默认性别（未知）
            pstm.setString(4, entity.getType());
            return pstm.executeUpdate(); // 返回受影响行数，服务层判断是否插入成功
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户详情插入数据库失败", e);
        } finally {
            DBUtils.close(pstm); // 只释放Statement，连接由服务层事务管理
        }
    }

    /**
     * 无事务的插入（备用，自动管理连接）
     */
    @Override
    public int insert(Userinfo entity) {
        Connection con = null;
        try {
            con = DBUtils.getConnection();
            return insert(entity, con); // 复用带连接的insert方法，减少冗余
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户详情插入失败", e);
        } finally {
            DBUtils.close(con); // 单独使用时自动关闭连接
        }
    }

    /**
     * 物理删除（单独使用，自动管理连接）
     */
    @Override
    public void deleteById(String username) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("删除用户详情的用户名不能为空");
        }

        Connection con = null;
        PreparedStatement pstm = null;
        try {
            con = DBUtils.getConnection();
            String sql = "delete from userinfo where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, username);
            pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户详情物理删除失败", e);
        } finally {
            DBUtils.close(pstm, con);
        }
    }

    /**
     * 带事务的物理删除（服务层注销功能-物理删除方案用）
     */
    public int delete(String username, Connection con) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("删除用户详情的用户名不能为空");
        }

        PreparedStatement pstm = null;
        try {
            String sql = "delete from userinfo where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, username);
            return pstm.executeUpdate(); // 返回受影响行数，服务层判断是否删除成功
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户详情事务删除失败", e);
        } finally {
            DBUtils.close(pstm);
        }
    }

    /**
     * 根据用户名查询用户详情（服务层展示用户信息功能用）
     */
    @Override
    public Userinfo selectById(String username) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("查询用户详情的用户名不能为空");
        }

        Connection con = null;
        PreparedStatement pstm = null;
        ResultSet res = null;
        try {
            con = DBUtils.getConnection();
            String sql = "select username, email, gender, type from userinfo where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, username);
            res = pstm.executeQuery();

            if (res.next()) {
                Userinfo userinfo = new Userinfo();
                // 使用列名获取，避免表字段顺序变更导致的bug
                userinfo.setUsername(res.getString("username"));
                userinfo.setEmail(res.getString("email"));
                userinfo.setGender(res.getInt("gender"));
                userinfo.setType(res.getString("type"));
                return userinfo;
            }
            return null; // 未查到返回null
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("查询用户详情失败", e);
        } finally {
            // 按顺序释放资源：ResultSet -> PreparedStatement -> Connection
            DBUtils.close(res, pstm, con);
        }
    }
    @Override
    public int update(Userinfo entity, Connection con) {
        if (entity == null || entity.getUsername() == null || entity.getUsername().isEmpty()) {
            throw new IllegalArgumentException("更新用户详情的用户名不能为空");
        }
        if (entity.getEmail() == null || entity.getEmail().isEmpty() || entity.getType() == null || entity.getType().isEmpty()) {
            throw new IllegalArgumentException("邮箱和用户类型不能为空");
        }

        PreparedStatement pstm = null;
        try {
            String sql = "update userinfo set email = ?, gender = ?, type = ? where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, entity.getEmail());
            pstm.setInt(2, entity.getGender() != null ? entity.getGender() : 0);
            pstm.setString(3, entity.getType());
            pstm.setString(4, entity.getUsername());
            return pstm.executeUpdate(); // 返回受影响的行数
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户详情更新失败", e);
        } finally {
            DBUtils.close(pstm);
        }
    }
}
