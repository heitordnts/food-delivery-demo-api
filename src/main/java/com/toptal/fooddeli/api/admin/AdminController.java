package com.toptal.fooddeli.api.admin;

import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private UserService userService;

    @GetMapping("/users")
    public List<User> getALlUsers() {
        return userService.findAll();
    }

    @PostMapping("/users")
    public List<User> createUser() {
        return userService.findAll();
    }

    @PutMapping("/users/{id}")
    public List<User> updateUser() {
        return userService.findAll();
    }

    @PutMapping("/users/{id}/block")
    public List<User> blockUser() {
        return userService.findAll();
    }
   /*
    GET	/api/admin/users	List all users (with roles, status)
    GET	/api/admin/users/{id}	Get details of a single user
    POST	/api/admin/users	Create a new user (any role)
    PUT	/api/admin/users/{id}	Update user info (name, email, role)
    PATCH	/api/admin/users/{id}/block	Block or unblock a user
    DELETE	/api/admin/users/{id}	Delete a user except built-in admin

    GET	/api/admin/restaurants	List all restaurants
    GET	/api/admin/restaurants/{id}	Get restaurant details
    POST	/api/admin/restaurants	Create a new restaurant
    PUT	/api/admin/restaurants/{id}	Update restaurant info
    DELETE	/api/admin/restaurants/{id}	Delete a restaurant

    GET	/api/admin/meals	List all meals
    GET	/api/admin/meals/{id}	Get meal details
    POST	/api/admin/meals	Create a meal (assign to a restaurant)
    PUT	/api/admin/meals/{id}	Update meal info
    DELETE	/api/admin/meals/{id}	Delete a meal
    */
}
