package com.learn.fingerprint_sourceafis.Controllers;

import com.learn.fingerprint_sourceafis.Commons.ApiResponse;
import com.learn.fingerprint_sourceafis.Dtos.Requests.User.UserRequest;
import com.learn.fingerprint_sourceafis.Dtos.Responses.UserResponse;
import com.learn.fingerprint_sourceafis.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@RequestParam UserRequest userRequest){
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.OK.value(), "User Get Successfully", userService.getUserById(id)), HttpStatus.OK);
    }

    @GetMapping("/by/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getById(@PathVariable Integer id){
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.OK.value(), "User Get Successfully", userService.getUserById(id)), HttpStatus.OK);
    }



}
