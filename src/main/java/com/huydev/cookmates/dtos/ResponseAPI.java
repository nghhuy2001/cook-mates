package com.huydev.cookmates.dtos;

import com.huydev.cookmates.entity.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseAPI {
    private boolean status;
    private String message;
}
