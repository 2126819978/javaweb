package cn.edu.pzhu.javaweb.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * 非Spring依赖的BCrypt加密工具类（替代Spring版本，避免依赖报错）
 */
public class PasswordEncoderUtil {
    // 加密强度（4~31，默认10）
    private static final int ROUNDS = 10;

    /**
     * 加密明文密码（自动生成盐值）
     */
    public static String encrypt(String rawPassword) {
        String salt = BCrypt.gensalt(ROUNDS);
        return BCrypt.hashpw(rawPassword, salt);
    }

    /**
     * 验证密码
     */
    public static boolean verify(String rawPassword, String encodedPassword) {
        return BCrypt.checkpw(rawPassword, encodedPassword);
    }
}