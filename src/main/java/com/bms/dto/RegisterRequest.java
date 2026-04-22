package com.bms.dto;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RegisterRequest {
    @NotBlank           public String name;
    @Email @NotBlank    public String email;
    @NotBlank @Size(min=6) public String password;
}
