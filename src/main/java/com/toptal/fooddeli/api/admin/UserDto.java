package com.toptal.fooddeli.api.admin;

import com.toptal.fooddeli.auth.constant.Role;
import com.toptal.fooddeli.auth.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    private String email;
    private String password;
    private String role;
    private boolean blocked;

    public static UserDto fromEntity(User entity) {
        return new UserDto(entity.getId(),
                entity.getEmail(),
                null,
                entity.getRole().name(),
                entity.isBlocked());
    }
}
