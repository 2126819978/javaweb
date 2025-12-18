package cn.edu.pzhu.javaweb.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

/**
 * 数据库连接工具类
 * 负责加载数据库配置、注册驱动、获取连接和释放资源
 */
public class DBUtils {
    // 数据库连接参数
    private static String url;
    private static String user;
    private static String password;
    private static String driver;
    
    // 静态代码块，只执行一次，用于加载配置和注册驱动
    static {
        try {
            // 使用类加载器加载根目录下的db.properties文件
            InputStream is = DBUtils.class.getClassLoader().getResourceAsStream("db.properties");
            if (is == null) {
                throw new RuntimeException("找不到db.properties配置文件");
            }
            
            // 加载配置文件内容
            Properties props = new Properties();
            props.load(is);
            
            // 读取配置参数
            url = props.getProperty("url");
            user = props.getProperty("user");
            password = props.getProperty("password");
            driver = props.getProperty("driver");
            
            // 注册数据库驱动
            Class.forName(driver);
            
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("加载数据库配置文件失败", e);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("数据库驱动类未找到", e);
        }
    }
    
    /**
     * 获取数据库连接
     * @return 数据库连接对象
     * @throws SQLException 数据库连接异常
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    /**
     * 释放资源：结果集、语句对象、连接
     * @param rs 结果集
     * @param stmt 语句对象
     * @param conn 数据库连接
     */
    public static void close(ResultSet rs, Statement stmt, Connection conn) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                try {
                    if (conn != null) {
                        conn.close();
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    /**
     * 释放资源：语句对象、连接（无结果集）
     * @param stmt 语句对象
     * @param conn 数据库连接
     */
    public static void close(Statement stmt, Connection conn) {
        close(null, stmt, conn);
    }
    
    /**
     * 释放资源：仅连接（无结果集和语句对象）
     * @param conn 数据库连接
     */
    public static void close(Connection conn) {
        close(null, null, conn);
    }
    
    /**
     * 释放资源：无连接
     * @param stmt 命令对象
     */
    public static void close(Statement stmt) {
        close(null, stmt, null);
    }
    
    /**
     * 释放资源：结果集、预编译语句对象、连接
     * @param rs 结果集
     * @param pstmt 预编译语句对象
     * @param conn 数据库连接
     */
    public static void close(ResultSet rs, PreparedStatement pstmt, Connection conn) {
        close(rs, (Statement)pstmt, conn);
    }
    
    /**
     * 释放资源：预编译语句对象、连接（无结果集）
     * @param pstmt 预编译语句对象
     * @param conn 数据库连接
     */
    public static void close(PreparedStatement pstmt, Connection conn) {
        close(null, (Statement)pstmt, conn);
    }
}

