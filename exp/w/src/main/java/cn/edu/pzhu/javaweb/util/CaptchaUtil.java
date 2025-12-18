package cn.edu.pzhu.javaweb.util;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Random;

public class CaptchaUtil {
    // 验证码图像
    private BufferedImage image;
    // 验证码正确答案
    private String ans;

    // 字符集：排除易混淆的字符（如0和O、1和I等）
    private static final String CHAR_SET = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789";
    private static final Random random = new Random();

    /**
     * 获取验证码图像
     */
    public BufferedImage getImage() {
        return image;
    }

    /**
     * 获取验证码正确答案
     */
    public String getAns() {
        return ans;
    }

    /**
     * 初始化验证码（生成图像和答案）
     * @param width 图像宽度
     * @param height 图像高度
     * @param charCount 验证码字符数量
     */
    public void init(int width, int height, int charCount) {
        // 1. 创建图像
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // 2. 绘制背景（浅色）
        g.setColor(new Color(240, 240, 240)); // 浅灰色背景
        g.fillRect(0, 0, width, height);

        // 3. 生成随机验证码字符
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < charCount; i++) {
            int index = random.nextInt(CHAR_SET.length());
            char c = CHAR_SET.charAt(index);
            sb.append(c);
        }
        ans = sb.toString();

        // 4. 绘制验证码字符（随机颜色、大小、旋转角度）
        g.setFont(new Font("Arial", Font.BOLD, height - 4)); // 基础字体
        for (int i = 0; i < charCount; i++) {
            // 随机颜色（深色，与背景区分）
            g.setColor(new Color(
                    random.nextInt(80),   // R（0-80，深色）
                    random.nextInt(80),   // G
                    random.nextInt(150)   // B
            ));

            // 随机字符大小（在基础大小上下浮动）
            int fontSize = height - 4 + random.nextInt(6) - 3;
            g.setFont(new Font("Arial", Font.BOLD, fontSize));

            // 随机旋转角度（-30°到30°）
            int angle = random.nextInt(60) - 30;
            g.rotate(Math.toRadians(angle), width / charCount * i + 15, height / 2);

            // 绘制字符
            g.drawString(String.valueOf(ans.charAt(i)), 
                    width / charCount * i + 5,  // x坐标
                    height / 2 + fontSize / 3); // y坐标（居中对齐）

            // 恢复旋转角度
            g.rotate(-Math.toRadians(angle), width / charCount * i + 15, height / 2);
        }

        // 5. 添加干扰线（直线）
        for (int i = 0; i < 3; i++) {
            g.setColor(new Color(random.nextInt(150), random.nextInt(150), random.nextInt(150)));
            g.drawLine(
                    random.nextInt(width/4), 
                    random.nextInt(height), 
                    random.nextInt(width/4)+width*3/4, 
                    random.nextInt(height)
            );
        }

        // 6. 添加干扰点（噪点）
        for (int i = 0; i < width * height / 30; i++) {
            g.setColor(new Color(random.nextInt(200), random.nextInt(200), random.nextInt(200)));
            g.fillOval(
                    random.nextInt(width), 
                    random.nextInt(height), 
                    2, 2  // 点的大小
            );
        }

        // 7. 释放资源
        g.dispose();
    }

    /**
     * 将验证码图像转换为字节数组（用于网络传输）
     * @return 图像字节数组
     * @throws IOException 转换失败时抛出
     */
    public byte[] getImageBytes() throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ImageIO.write(image, "jpg", bos); // 以JPG格式写入
        return bos.toByteArray();
    }
}