package com.Jamdam.User.DTO;

import lombok.Data;

@Data
public class UserRequest {
    private String firstname;
    private String lastname;
    private String email;
    private String phone_number;
    private AddressDTO address;
}
