package com.linshuo.second_hand.common;


import com.linshuo.second_hand.common.enums.ResultCodeEnum;
// 修改后（添加泛型）
//统一响应结果封装类，封装了统一的响应结果，简化Controller层的返回处理
public class Result {
    private Boolean success;  // 是否成功
    private Integer code;     // 状态码，数字类型（符合接口文档要求）
    private String msg;
    private String message;    // msg的别名，用于前端兼容
    private Object data;
    private Result(Object data) {
        this.data = data;
    }

    public Result() {
    }

    public static Result success() {
        Result tResult = new Result();
        tResult.setSuccess(true);
        tResult.setCode(Integer.parseInt(ResultCodeEnum.SUCCESS.code));
        tResult.setMsg(ResultCodeEnum.SUCCESS.msg);
        tResult.setMessage(ResultCodeEnum.SUCCESS.msg);
        return tResult;
    }

    public static Result success(Object data) {
        Result tResult = new Result (data);
        tResult.setSuccess(true);
        tResult.setCode(Integer.parseInt(ResultCodeEnum.SUCCESS.code));
        tResult.setMsg(ResultCodeEnum.SUCCESS.msg);
        tResult.setMessage(ResultCodeEnum.SUCCESS.msg);
        return tResult;
    }

    public static Result error() {
        Result tResult = new Result();
        tResult.setSuccess(false);
        tResult.setCode(Integer.parseInt(ResultCodeEnum.SYSTEM_ERROR.code));
        tResult.setMsg(ResultCodeEnum.SYSTEM_ERROR.msg);
        tResult.setMessage(ResultCodeEnum.SYSTEM_ERROR.msg);
        return tResult;
    }

    public static Result error(String code, String msg) {
        Result tResult = new Result();
        tResult.setSuccess(false);
        try {
            tResult.setCode(Integer.parseInt(code));
        } catch (NumberFormatException e) {
            tResult.setCode(500); // 默认500
        }
        tResult.setMsg(msg);
        tResult.setMessage(msg);
        return tResult;
    }

    public static Result error(ResultCodeEnum resultCodeEnum) {
        Result tResult = new Result();
        tResult.setSuccess(false);
        try {
            tResult.setCode(Integer.parseInt(resultCodeEnum.code));
        } catch (NumberFormatException e) {
            tResult.setCode(500); // 默认500
        }
        tResult.setMsg(resultCodeEnum.msg);
        tResult.setMessage(resultCodeEnum.msg);
        return tResult;
    }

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

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}