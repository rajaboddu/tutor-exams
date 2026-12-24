package com.tutor.exams.exams.response;

public class StatusResponse {

    private int code;

    private String message;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public StatusResponse withCode(int code){
        this.code = code;
        return this;
    }

    public StatusResponse withMessage(String msg){
        this.message = msg;
        return this;
    }

}
