package com.Jamdam.User.Controller;


import com.Jamdam.User.DTO.UserRequest;
import com.Jamdam.User.DTO.UserResponse;
import com.Jamdam.User.Services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    private Logger logger = LoggerFactory.getLogger(UserController.class);


    @GetMapping
    public ResponseEntity<List<UserResponse>> getallusers(){
        return new ResponseEntity<>(userService.getall(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> adduser(@RequestBody UserRequest userRequest){
        userService.addusers(userRequest);
        return new ResponseEntity<>("Entry added successfully", HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getoneuser(@PathVariable Integer id){
        logger.info("Fetching user with id " + id);
        UserResponse specuser = userService.fetchoneuser(id);
        if(specuser == null){
            return new ResponseEntity<>(specuser, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(specuser, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRequest> updateuser(@PathVariable Integer id , @RequestBody UserRequest userRequest){
        UserRequest newuser = userService.updateoneuser(id , userRequest);
        if (newuser == null) {
            return new ResponseEntity<>(newuser, HttpStatus.NOT_ACCEPTABLE);
        }
        else {
            return new ResponseEntity<>(newuser, HttpStatus.OK);
        }
    }
}
