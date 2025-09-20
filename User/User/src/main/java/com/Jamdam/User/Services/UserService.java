package com.Jamdam.User.Services;


import com.Jamdam.User.DTO.AddressDTO;
import com.Jamdam.User.DTO.UserRequest;
import com.Jamdam.User.DTO.UserResponse;
import com.Jamdam.User.Model.Address;
import com.Jamdam.User.Model.User;
import com.Jamdam.User.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    List<User> userlist = new ArrayList<>();
    private int nextid = 1;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getall() {
        List<User> listuser = userRepository.findAll();
        List<UserResponse> userResponseList = new ArrayList<>();
        for(User user : listuser){
            userResponseList.add(maptoUserResponse(user));
        }
        return userResponseList;
    }


    public void addusers(UserRequest userRequest) {
        User user = new User();
        mapuserRequesttoUser(userRequest, user);
        userRepository.save(user);
    }

    public UserResponse fetchoneuser(Integer id) {
         User userbyid = userRepository.findById(id).orElse(null);
        if (userbyid != null) {
            return maptoUserResponse(userbyid);
        }
        else{
            return null;
        }
    }


    public UserRequest updateoneuser(Integer id , UserRequest updateduser) {
        User founduser =  userRepository.findById(id)
                .map(existingUser -> {
                    existingUser.setFirstname(updateduser.getFirstname());
                    existingUser.setLastname(updateduser.getLastname());
                    return userRepository.save(existingUser); // ✅ return the updated User
                }).orElse(null); // ✅ return null if not found
        mapuserRequesttoUser(updateduser, founduser);
        return updateduser;
    }

    public UserResponse maptoUserResponse(User user){
        UserResponse userResponse = new UserResponse();
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setFirstname(user.getFirstname());
        userResponse.setLastname(user.getLastname());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone_number(user.getPhone_number());
        userResponse.setRole(user.getRole());
        if(user.getAddress() != null){
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getZipcode());
            userResponse.setAddress(addressDTO);
        }
        return userResponse;
    }

    private void mapuserRequesttoUser(UserRequest userRequest, User user) {
        user.setFirstname(userRequest.getFirstname());
        user.setLastname(userRequest.getLastname());
        user.setEmail(userRequest.getEmail());
        user.setPhone_number(userRequest.getPhone_number());

        if(userRequest.getAddress() != null){
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setZipcode(userRequest.getAddress().getZipcode());
            user.setAddress(address);
        }
    }
}

