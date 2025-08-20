package com.think.ecom.response;

import java.time.Instant;

import org.slf4j.MDC;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseMetadata {
	
    private String requestId;
    private String timestamp;
    private String version;
    private String correlationId;
    private Long executionTime;
    
    public static ResponseMetadata current() {
        return ResponseMetadata.builder()
                .requestId(MDC.get("requestId"))
                .correlationId(MDC.get("correlationId"))
                .timestamp(Instant.now().toString())
                .version("v1")
                .executionTime(getExecutionTime())
                .build();
    }
    
    private static Long getExecutionTime() {
        String startTime = MDC.get("startTime");
        if (startTime != null) {
            return System.currentTimeMillis() - Long.parseLong(startTime);
        }
        return null;
    }
    
}