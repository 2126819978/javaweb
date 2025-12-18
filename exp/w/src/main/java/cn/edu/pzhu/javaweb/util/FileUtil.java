package cn.edu.pzhu.javaweb.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.UUID;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import cn.edu.pzhu.javaweb.pojo.Result;



public class FileUtil {
	private static String path = "d:/upload/";
	private static double size = 100 * 1024 * 1024; //100M

	public static void setPath(String path) {
		FileUtil.path = path;
	}

	public static void setSize(double size) {
		FileUtil.size = size;
	}
	
	/**
	 * 删除指定路径的文件
	 * @param filepath 文件路径
	 * @return 
	 */
	public static Result<String> deleteFile(String filepath) {
		File file = new File(path + filepath);
		try {
			if (file.exists()) {
				file.delete();
			}
			return Result.success("文件删除成功!");
		} catch (Exception e) {
			e.printStackTrace();
			return Result.fail("文件删除失败!");
		}
	}
	
	/**
	 * 上传文件到服务器
	 * @param filePart 文件资源
	 * @return 文件上传成功，在data中保存文件服务器地址
	 */
	public static Result<String> uploadFile(Part filePart) {
		if (filePart==null || filePart.getSize()==0 || filePart.getSubmittedFileName()==null || filePart.getSubmittedFileName().equals("")) {
			return Result.fail("文件信息不完整!");
		}
		try {
			// "文件大小不能超过100MB"
			if (filePart.getSize() > size) {
				filePart.delete();
				return Result.fail("文件不能超过100M!");
			}
			String oldName = filePart.getSubmittedFileName();
			String newName = UUID.randomUUID().toString() + oldName.substring(oldName.lastIndexOf("."));
			filePart.write(path + newName);
			System.out.println("文件保存至：" + path + newName);
			return Result.success("文件上传成功!",newName);
		} catch (Exception e) {
			e.printStackTrace();
			return Result.fail("文件上传失败!");
		}
	}

	/**
	 * 
	 * @param filepath 文件路径	
	 * @param response HttpServletResponse
	 * @return 
	 */
	public static Result<String> downloadFile(String filepath, HttpServletResponse response) {
		try {
			File file = new File(path + filepath);
			System.out.println(path+filepath);
			if (!file.exists()) {
				return Result.fail("资源已丢失或不可用!");
			}
			response.reset();
			response.setCharacterEncoding("UTF-8");			
			response.setHeader("Content-Disposition", "attachment;fileName=" + filepath);
			InputStream input = new FileInputStream(file);
			ServletOutputStream out = response.getOutputStream();
			byte[] buff = new byte[1024];
			int len;
			while ((len = input.read(buff)) != -1) {
				out.write(buff, 0, len);
				out.flush();
			}
			input.close();
			out.close();			
			return Result.success("文件下载成功!");
		} catch (Exception e) {
			return Result.fail("下载过程被用户中断!");
		}

	}
	/**
	 * 
	 * @param fileName 下载之后准备重命名的文件名
	 * @param filepath 文件的下载路径	
	 * @param response HttpServletResponse
	 * @return 
	 */
	public static Result<String> downloadFile(String fileName, String filepath, HttpServletResponse response) {
		try {
			File file = new File(path + filepath);
			System.out.println(path+filepath);
			if (!file.exists()) {
				return Result.fail("资源已丢失或不可用!");
			}
			response.reset();
			response.setCharacterEncoding("UTF-8");
			fileName = URLEncoder.encode(fileName, "UTF-8") + filepath.substring(filepath.lastIndexOf("."));
			response.setHeader("Content-Disposition", "attachment;fileName=" + fileName);
			InputStream input = new FileInputStream(file);
			ServletOutputStream out = response.getOutputStream();
			byte[] buff = new byte[1024];
			int len;
			while ((len = input.read(buff)) != -1) {
				out.write(buff, 0, len);
				out.flush();
			}
			input.close();
			out.close();			
			return Result.success("文件下载成功!");
		} catch (Exception e) {
			return Result.fail("下载过程被用户中断!");
		}

	}
}