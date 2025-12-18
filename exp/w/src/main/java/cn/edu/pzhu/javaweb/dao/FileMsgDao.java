package cn.edu.pzhu.javaweb.dao;

import java.util.List;

import cn.edu.pzhu.javaweb.pojo.FileMsg;

public interface FileMsgDao extends BaseDao<FileMsg,Integer>{
	List<FileMsg> selectAll();
	List<FileMsg> selectByRange(int num,int start);
	}
