package com.zol_acc.backend.dto;

import lombok.Data;


@Data
public class AuthRequest {
    private String email;
    private String password;
}
