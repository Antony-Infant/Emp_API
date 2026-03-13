package com.Anton.Student.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorResponseFormat {
    private LocalDateTime time;
    private int status;
    private String error;
    private String desc;
    private String url;
}
