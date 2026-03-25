package com.cmt.likesystemproject.pojo;


public class Result {
    //  状态码
    //  成功返回 200
    //  前端错误 400
    //  后端出错 500
    private int code;
    private String message;
    private Object data;

    public Result(int code,String message,Object data){
        this.code = code;
        this.message = message;
        this.data=data;
    }

    public int getCode() {
        return code;
    }

    public Object getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    //成功 返回无数据的对象
    public static Result success(){
        return new Result(200,"操作成功",null);
    }

    //成功 返回有数据的对象
    public static Result success(String info,Object data){
        return new Result(200,info,data);

    }

    //成功 返回结果
    public static Result success(String info){
        return new Result(200,info,null);

    }

    // 失败
    // 错误代码由后端判断并返回
    public static Result error(int code,String data){

        return new Result(code,data,null);
    }

    public static Result error(String info){
        return new Result(400,info,null);

    }
}
