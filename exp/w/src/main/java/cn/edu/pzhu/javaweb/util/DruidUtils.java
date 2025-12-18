package cn.edu.pzhu.javaweb.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DruidUtils {

	/**
	 * Druid数据库连接池工具类
	 * 功能：初始化数据源、提供连接获取，内部处理异常
	 */
	    // 数据源实例（全局唯一）
	    private static DataSource dataSource;

	    // 静态初始化块：加载配置并初始化数据源
	    static {
	        try {
	            // 1. 读取根目录下的druid.properties配置文件
	            Properties prop = new Properties();
	            // 使用类加载器获取配置文件输入流（确保文件在classpath根目录）
	            InputStream is = DruidUtils.class.getClassLoader().getResourceAsStream("druid.properties");
	            if (is == null) {
	                throw new RuntimeException("未找到druid.properties配置文件，请检查文件是否在根目录");
	            }
	            prop.load(is);

	            // 2. 通过Druid工厂创建数据源
	            dataSource = DruidDataSourceFactory.createDataSource(prop);

	        } catch (IOException e) {
	            // 配置文件读取失败
	            System.err.println("Druid初始化失败：配置文件读取错误 - " + e.getMessage());
	            throw new RuntimeException("数据源初始化失败", e);
	        } catch (Exception e) {
	            // 数据源创建失败（如配置参数错误）
	            System.err.println("Druid初始化失败：数据源创建错误 - " + e.getMessage());
	            throw new RuntimeException("数据源初始化失败", e);
	        }
	    }

	    /**
	     * 对外提供DataSource实例
	     * @return 初始化好的DataSource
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
	            // 从数据源获取连接
	            return dataSource.getConnection();
	        } catch (SQLException e) {
	            // 内部打印异常，不抛出
	            System.err.println("获取数据库连接失败：" + e.getMessage());
	            return null;
	        }
	    }
    @Test
    public void test() {
 	  for(int i=1;i<=11;i++) {
 	  	Connection con=DruidUtils.getConnection();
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
