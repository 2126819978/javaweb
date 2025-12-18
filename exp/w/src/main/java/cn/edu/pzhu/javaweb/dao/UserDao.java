package cn.edu.pzhu.javaweb.dao;

import java.sql.Connection;
import cn.edu.pzhu.javaweb.pojo.User;

public interface UserDao {
    // 带事务的插入（注册功能用，服务层传入连接）
    int insert(User entity, Connection con);

    // 无事务的插入（备用）
    int insert(User entity);

    // 物理删除（单独使用，自动管理连接）
    void deleteById(String username);

    // 带事务的物理删除（服务层多表删除用）
    int delete(String username, Connection con);

    // 全字段更新（更新用户基本信息）
    void update(User entity);

    // 根据用户名查询（登录、校验用户存在性用）
    User selectById(String username);

    // 修改密码（带事务，服务层密码修改功能用）
    int updatePassword(String username, String newPassword, Connection con);

    // 修改用户状态（带事务，服务层注销功能-逻辑删除用）
    int updateStatus(String username, int status, Connection con);
}