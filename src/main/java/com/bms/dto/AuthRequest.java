package com.bms.dto;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AuthRequest {
    @Email @NotBlank public String email;
    @NotBlank        public String password;
}
