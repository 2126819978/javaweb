package cn.edu.pzhu.javaweb.pojo;

import java.io.Serializable;

/**
 * 前后端数据交换统一响应类
 * 封装响应状态、消息和数据，便于前端统一处理
 * @param <T> 响应数据的数据类型
 */
public class Result<T> implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// 状态码：200表示成功，其他表示错误
    private int code;

    // 响应消息
    private String msg;

    // 响应数据
    private T data;

    // 构造方法私有化，通过静态方法创建对象
    private Result() {}

    /**
     * 成功响应（无数据）
     * @param <T> 数据类型
     * @return 成功响应对象
     */
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.code = 1;
        result.msg = "操作成功";
        result.data = null;
        return result;
    }

    /**
     * 成功响应（带数据）
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 成功响应对象
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.code = 1;
        result.msg = "操作成功";
        result.data = data;
        return result;
    }

    /**
     * 成功响应（自定义消息+数据）
     * @param msg 自定义消息
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 成功响应对象
     */
    public static <T> Result<T> success(String msg, T data) {
        Result<T> result = new Result<>();
        result.code = 1;
        result.msg = msg;
        result.data = data;
        return result;
    }

    /**
     * 失败响应（默认消息）
     * @param <T> 数据类型
     * @return 失败响应对象
     */
    public static <T> Result<T> fail() {
        Result<T> result = new Result<>();
        result.code = 0;
        result.msg = "操作失败";
        result.data = null;
        return result;
    }

    /**
     * 失败响应（自定义消息）
     * @param msg 失败原因描述
     * @param <T> 数据类型
     * @return 失败响应对象
     */
    public static <T> Result<T> fail(String msg) {
        Result<T> result = new Result<>();
        result.code = 0;
        result.msg = msg;
        result.data = null;
        return result;
    }

    /**
     * 失败响应（自定义消息+数据）
     * @param msg 失败原因描述
     * @param data 相关数据（如错误详情）
     * @param <T> 数据类型
     * @return 失败响应对象
     */
    public static <T> Result<T> fail(String msg, T data) {
        Result<T> result = new Result<>();
        result.code = 0;
        result.msg = msg;
        result.data = data;
        return result;
    }

    // 自定义状态码响应（适用于更复杂的状态场景）
    public static <T> Result<T> build(Integer code, String msg, T data) {
        Result<T> result = new Result<>();
        result.code = code;
        result.msg = msg;
        result.data = data;
        return result;
    }

    // get/set方法
    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Result{" +
                "code=" + code +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }
}