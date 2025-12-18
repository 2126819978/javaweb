package cn.edu.pzhu.javaweb.util;

import com.mchange.v2.c3p0.ComboPooledDataSource;
import javax.sql.DataSource;

import org.junit.Test;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * C3P0数据库连接池工具类
 * 配置文件：根目录下的c3p0-config.xml
 */
public class C3P0Utils {
    // 数据源实例（C3P0会自动读取根目录的c3p0-config.xml配置）
    private static DataSource dataSource;

    // 静态初始化块：初始化数据源
    static {
        try {
            // 初始化C3P0数据源（自动加载c3p0-config.xml）
            dataSource = new ComboPooledDataSource();
        } catch (Exception e) {
            // 初始化失败时内部打印异常
            System.err.println("C3P0数据源初始化失败：" + e.getMessage());
            throw new RuntimeException("数据源初始化异常", e);
        }
    }

    /**
     * 对外提供DataSource实例
     * @return 初始化后的DataSource
     */
    public static DataSource getDataSource() {
        return dataSource;
    }

    /**
     * 从连接池获取数据库连接
     * 异常时内部打印日志，返回null
     * @return 数据库连接（成功）或null（失败）
     */
    public static Connection getConnection() {
        try {
            return dataSource.getConnection();
        } catch (SQLException e) {
            // 内部打印异常，不向外抛出
            System.err.println("获取数据库连接失败：" + e.getMessage());
            return null;
        }
    }


    @Test
   public void test() {
	  for(int i=1;i<=11;i++) {
	  	Connection con=C3P0Utils.getConnection();
	  	System.out.println(i+":"+con);
	  	if(i==5) {
	  		try {
				con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
	  	}
	}
}
}
