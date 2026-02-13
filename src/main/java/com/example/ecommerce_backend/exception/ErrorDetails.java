package com.example.ecommerce_backend.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor // Framework uyumluluğu için eklendi
public class ErrorDetails {
    private LocalDateTime timestamp;
    private String message;
    private String details;
}