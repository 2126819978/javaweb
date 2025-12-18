package cn.edu.pzhu.javaweb.dao;

import java.sql.Connection;
import cn.edu.pzhu.javaweb.pojo.Userinfo;

public interface UserinfoDao {
    // 带事务的插入
    int insert(Userinfo entity, Connection con);

    // 无事务的插入
    int insert(Userinfo entity);

    // 物理删除（单独使用）
    void deleteById(String username);

    // 带事务的物理删除（配合服务层多表删除）
    int delete(String username, Connection con);

    // 根据用户名查询
    Userinfo selectById(String username);
    
    int update(Userinfo entity, Connection con);
    
  }