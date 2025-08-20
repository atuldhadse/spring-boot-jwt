package com.think.ecom.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDto<T> {
	
    private String status;
    private T data;
    private String message;
    private ResponseMetadata metadata;
    private List<ValidationError> errors;
    private PaginationInfo pagination;
    
    public static <T> ResponseDto<T> success(T data) {
        return ResponseDto.<T>builder()
                .status("success")
                .data(data)
                .metadata(ResponseMetadata.current())
                .build();
    }
    
    public static <T> ResponseDto<T> success(T data, String message) {
        return ResponseDto.<T>builder()
                .status("success")
                .data(data)
                .message(message)
                .metadata(ResponseMetadata.current())
                .build();
    }
    
    public static <T> ResponseDto<T> error(String message, List<ValidationError> errors) {
        return ResponseDto.<T>builder()
                .status("error")
                .message(message)
                .errors(errors)
                .metadata(ResponseMetadata.current())
                .build();
    }
    
}