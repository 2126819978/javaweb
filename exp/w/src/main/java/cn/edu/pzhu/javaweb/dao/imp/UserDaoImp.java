package cn.edu.pzhu.javaweb.dao.imp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import cn.edu.pzhu.javaweb.dao.UserDao;
import cn.edu.pzhu.javaweb.pojo.User;
import cn.edu.pzhu.javaweb.util.DBUtils;

public class UserDaoImp implements UserDao {

    /**
     * 带事务的插入（服务层注册功能调用，使用外部事务连接）
     */
    @Override
    public int insert(User entity, Connection con) {
        PreparedStatement pstm = null;
        try {
            // 明确字段顺序，避免表结构变更影响
            String sql = "insert into user (username, password, status) values (?, ?, ?)";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, entity.getUsername());
            pstm.setString(2, entity.getPassword());
            // 默认为1（正常状态），防止传入null
            pstm.setInt(3, entity.getStatus() != null ? entity.getStatus() : 1);
            return pstm.executeUpdate(); // 返回受影响行数，服务层判断是否插入成功
        } catch (SQLException e) {
            e.printStackTrace();
            // 抛出运行时异常，让服务层捕获并回滚事务
            throw new RuntimeException("用户注册插入数据库失败", e);
        } finally {
            DBUtils.close(pstm); // 只释放Statement，连接由服务层事务管理
        }
    }

    /**
     * 无事务的插入（备用，自动管理连接）
     */
    @Override
    public int insert(User entity) {
        Connection con = null;
        try {
            con = DBUtils.getConnection();
            return insert(entity, con); // 复用带连接的insert方法，减少冗余
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户插入失败", e);
        } finally {
            DBUtils.close(con); // 单独使用时，自动关闭连接
        }
    }

    /**
     * 物理删除（单独使用，自动管理连接）
     */
    @Override
    public void deleteById(String username) {
        Connection con = null;
        PreparedStatement pstm = null;
        try {
            con = DBUtils.getConnection();
            String sql = "delete from user where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, username);
            pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户物理删除失败", e);
        } finally {
            DBUtils.close(pstm, con);
        }
    }

    /**
     * 带事务的物理删除（服务层注销功能-物理删除方案用）
     */
    @Override
    public int delete(String username, Connection con) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("删除用户的用户名不能为空");
        }

        PreparedStatement pstm = null;
        try {
            String sql = "delete from user where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, username);
            return pstm.executeUpdate(); // 返回受影响行数，服务层判断是否删除成功
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户事务删除失败", e);
        } finally {
            DBUtils.close(pstm);
        }
    }

    /**
     * 全字段更新（更新用户密码、状态等基本信息）
     */
    @Override
    public void update(User entity) {
        if (entity == null || entity.getUsername() == null || entity.getUsername().isEmpty()) {
            throw new IllegalArgumentException("更新用户的用户名不能为空");
        }

        Connection con = null;
        PreparedStatement pstm = null;
        try {
            con = DBUtils.getConnection();
            String sql = "update user set password = ?, status = ? where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, entity.getPassword());
            pstm.setInt(2, entity.getStatus() != null ? entity.getStatus() : 1);
            pstm.setString(3, entity.getUsername());
            pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户信息更新失败", e);
        } finally {
            DBUtils.close(pstm, con);
        }
    }

    /**
     * 根据用户名查询（服务层登录、校验用户存在性用）
     */
    @Override
    public User selectById(String username) {
        Connection con = null;
        PreparedStatement pstm = null;
        ResultSet res = null;
        try {
            con = DBUtils.getConnection();
            String sql = "select username, password, status from user where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, username);
            res = pstm.executeQuery();

            if (res.next()) {
                User user = new User();
                // 使用列名获取，避免表字段顺序变更导致的bug
                user.setUsername(res.getString("username"));
                user.setPassword(res.getString("password"));
                user.setStatus(res.getInt("status"));
                return user; // 查到用户返回，服务层用于校验
            }
            return null; // 未查到返回null
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("查询用户信息失败", e);
        } finally {
            // 按顺序释放资源：ResultSet -> PreparedStatement -> Connection
            DBUtils.close(res, pstm, con);
        }
    }

    /**
     * 修改密码（服务层修改密码功能用，带事务）
     */
    @Override
    public int updatePassword(String username, String newPassword, Connection con) {
        if (username == null || username.isEmpty() || newPassword == null || newPassword.isEmpty()) {
            throw new IllegalArgumentException("用户名和新密码不能为空");
        }

        PreparedStatement pstm = null;
        try {
            String sql = "update user set password = ? where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setString(1, newPassword);
            pstm.setString(2, username);
            return pstm.executeUpdate(); // 返回受影响行数，服务层判断是否修改成功
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户密码修改失败", e);
        } finally {
            DBUtils.close(pstm);
        }
    }

    /**
     * 修改用户状态（服务层注销功能-逻辑删除用，带事务）
     */
    @Override
    public int updateStatus(String username, int status, Connection con) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        // 状态值校验：0=注销，1=正常
        if (status != 0 && status != 1) {
            throw new IllegalArgumentException("用户状态只能是0（注销）或1（正常）");
        }

        PreparedStatement pstm = null;
        try {
            String sql = "update user set status = ? where username = ?";
            pstm = con.prepareStatement(sql);
            pstm.setInt(1, status);
            pstm.setString(2, username);
            return pstm.executeUpdate(); // 返回受影响行数，服务层判断是否修改成功
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("用户状态修改失败", e);
        } finally {
            DBUtils.close(pstm);
        }
    }
}