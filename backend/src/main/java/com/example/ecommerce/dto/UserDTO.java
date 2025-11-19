package com.example.ecommerce.dto;

import com.example.ecommerce.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * User Data Transfer Object
 * 
 * Used for transferring user data in API requests/responses.
 * Excludes sensitive information like password.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private User.AccountType accountType;
    private String address;

    /**
     * Converts User entity to UserDTO
     * 
     * @param user User entity
     * @return UserDTO without password
     */
    public static UserDTO fromEntity(User user) {
        return new UserDTO(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getPhone(),
            user.getAccountType(),
            user.getAddress()
        );
    }
}

