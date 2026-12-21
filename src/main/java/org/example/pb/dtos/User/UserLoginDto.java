package org.example.pb.dtos.User;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginDto {

    @NotBlank(message = "Invalid Credential")
    private String email;

    @NotBlank(message = "Invalid Credential")
    private String password;
}
