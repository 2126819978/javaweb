package cn.edu.pzhu.javaweb.pojo;

public class User {
	private String username;
	private String password;
	private Integer status;
	//构造方法、get/set方法
	//lambok
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(String username, String password, Integer status) {
		super();
		this.username = username;
		this.password = password;
		this.status = status;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "User [username=" + username + ", password=" + password + ", status=" + status + "]";
	}
	

}
