package com.jamdam.Order.dto;

import com.jamdam.Order.model.User_role;
import lombok.Data;

@Data
public class UserResponse {
    private String id;
    private String firstname;
    private String lastname;
    private String email;
    private String phone_number;
    private User_role role;
    private AddressDTO address;
}
