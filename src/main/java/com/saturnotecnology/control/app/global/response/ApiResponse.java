package com.saturnotecnology.control.app.global.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(boolean success,List<T> list,T data,String message,ApiError error){

    public static <T> ApiResponse<T> ok(String message){
        return new ApiResponse<>(true,null,null,message,null);
    }
    public static <T> ApiResponse<T> ok(T data,String message){
        return new ApiResponse<>(true,null,data,message,null);
    }
    public static <T> ApiResponse<T> ok(List<T> list, String message){
        return new ApiResponse<>(true,list,null,message,null);
    }
    public static <T> ApiResponse<T> fail(ApiError error){
        return new ApiResponse<>(false,null,null,null,error);
    }
}
