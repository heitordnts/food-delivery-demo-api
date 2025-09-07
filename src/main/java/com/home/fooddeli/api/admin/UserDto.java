package com.home.fooddeli.api.admin;

import com.home.fooddeli.auth.entity.User;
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
