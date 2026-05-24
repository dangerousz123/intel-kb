package com.example.intel.common.result;

import lombok.Data;

@Data
public class Result<T> {

    private Integer code;
    private String message;
    private T data;

    public static <T> Result<T> success(T data){
        Result<T> r = new Result<>();
        r.setCode(200);
        r.setMessage("success");
        r.setData(data);
        return r;
    }

    public static Result success(){
        Result r = new Result<>();
        r.setCode(200);
        r.setMessage("success");
        return r;
    }

    public static Result fail(String message){
        Result r = new Result<>();
        r.setCode(500);
        r.setMessage(message);
        return r;
    }
}