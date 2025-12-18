package cn.edu.pzhu.javaweb.dao;

import java.io.Serializable;
import java.sql.Connection;

/**
 * 持久层公共接口，定义基础的数据操作规范
 * @param <T> 实体类类型
 * @param <ID> 主键类型，需实现Serializable接口
 */
public interface BaseDao<T, ID extends Serializable> {
    
    /**
     * 增加单条数据
     * @param entity 要保存的实体对象
     */
    int insert(T entity);
    
    int insert(T entity,Connection con);
    
    /**
     * 根据主键删除单条数据
     * @param id 要删除的实体主键
     */
    void deleteById(ID id);
    
    /**
     * 修改单条数据
     * @param entity 要更新的实体对象（需包含主键信息）
     */
    void update(T entity);
    
    /**
     * 根据主键查询单条数据
     * @param id 要查询的实体主键
     * @return 对应的实体对象，若不存在则返回null
     */
    T selectById(ID id);
}
