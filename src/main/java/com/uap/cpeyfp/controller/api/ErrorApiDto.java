package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Getter
@RequiredArgsConstructor
@GenerarTypescript
public class ErrorApiDto {
    private final String timestamp;
    private final int status;
    private final String error;
    private final String trace;
    private final String message;
    private final String path;
}
