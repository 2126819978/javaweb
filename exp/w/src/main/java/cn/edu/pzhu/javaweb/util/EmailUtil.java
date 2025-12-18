package cn.edu.pzhu.javaweb.util;

import java.security.SecureRandom;

import org.apache.commons.mail.SimpleEmail;

import cn.edu.pzhu.javaweb.pojo.Result;

public class EmailUtil {

	public Result<String> sendEmail(String toAddr) {
		        SimpleEmail simpleEmail= new SimpleEmail();
		        simpleEmail.setHostName("smtp.qq.com");//qq.com
		        simpleEmail.setSmtpPort(465);//（465）
		        simpleEmail.setSSLOnConnect(true);
		        simpleEmail.setAuthentication("2126819978@qq.com", "jgeiwjwyshfkjfeh");//用自己的

		        try {
		            simpleEmail.addTo(toAddr);
		            simpleEmail.setFrom("2@qq.com");
		            simpleEmail.setSubject("文件分享系统登录验证码");
		            String code=randCode();
		            simpleEmail.setMsg("你的登录验证码是："+code);
		            simpleEmail.send();
		            return Result.success("邮件发送成功",code);
		        } catch (Exception e) {
		            e.printStackTrace();
		            return Result.fail("邮件发送失败");
		        }
		    }
		    private String randCode() {
		        // 使用 SecureRandom 生成随机数（比 Random 更安全，避免伪随机漏洞）
		        SecureRandom random = new SecureRandom();
		        // 生成 0 ~ 999999 之间的随机整数（包含边界）
		        int randomNum = random.nextInt(1000000);
		        // 格式化：不足6位补前导0，确保结果是固定6位数字字符串
		        return String.format("%06d", randomNum);
		    }
			
	}

