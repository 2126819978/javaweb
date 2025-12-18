package cn.edu.pzhu.javaweb.service;

import java.util.List;

import cn.edu.pzhu.javaweb.pojo.FileMsg;
import cn.edu.pzhu.javaweb.pojo.Result;

public interface FileService {
	//1.查询所有文件
	Result<List<FileMsg>> showAllFiles();
	//2.分类查看
	//3.模糊查询
	
	//4.按照用户查询
	//5.上传文件
	public Result<String> shareFile(FileMsg fileMsg);
	//6.删除文件
	
	//7.修改文件
	Result <List<FileMsg>> showFilesByPage(int page,int num ,int totalpage);
}
