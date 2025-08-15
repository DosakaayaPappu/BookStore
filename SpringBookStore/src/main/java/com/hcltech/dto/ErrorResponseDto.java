package com.hcltech.dto;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.validation.FieldError;

public class ErrorResponseDto {
	
	private String msg;
	private String responseStatus;
	



	public ErrorResponseDto(String msg, String responseStatus) {
		super();
		this.msg = msg;
		this.responseStatus = responseStatus;

	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getResponseStatus() {
		return responseStatus;
	}

	public void setResponseStatus(String responseStatus) {
		this.responseStatus = responseStatus;
	}


	
	
	



	

}
