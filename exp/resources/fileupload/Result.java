package cn.edu.pzhu.util;

public class Result {
	private boolean success;
	private String data;
	private String msg;
	public Result() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Result(boolean success, String data, String msg) {
		super();
		this.success = success;
		this.data = data;
		this.msg = msg;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	@Override
	public String toString() {
		return "Result [success=" + success + ", data=" + data + ", msg=" + msg + "]";
	}
	
}
