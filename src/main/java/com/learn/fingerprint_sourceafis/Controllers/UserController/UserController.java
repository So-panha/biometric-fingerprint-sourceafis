package com.learn.fingerprint_sourceafis.Controllers.UserController;

import com.learn.fingerprint_sourceafis.Commons.ApiResponse;
import com.learn.fingerprint_sourceafis.Dtos.Requests.User.UserRequest;
import com.learn.fingerprint_sourceafis.Dtos.Responses.UserResponse;
import com.learn.fingerprint_sourceafis.Services.UserService;
import com.learn.fingerprint_sourceafis.Utils.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<ResponseUtil>> createUser(@RequestBody UserRequest userRequest){

        userService.createUser(userRequest);
        return new ResponseEntity<>(ResponseUtil.success(HttpStatus.CREATED.value(), "User Create Successfully"), HttpStatus.CREATED);

    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<ApiResponse<ResponseUtil>> updateUser(@PathVariable Integer id, @RequestBody UserRequest userRequest){

        userService.createUser(userRequest);
        return new ResponseEntity<>(ResponseUtil.success(HttpStatus.OK.value(), "User Update Successfully"), HttpStatus.OK);

    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(){

        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.OK.value(), "User Get Successfully", userService.getAllUsers()), HttpStatus.OK);

    }

    @GetMapping("/getBy/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getById(@PathVariable Integer id){

        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.OK.value(), "User Get Successfully", userService.getUserById(id)), HttpStatus.OK);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> deleteById(@PathVariable Integer id){
        userService.deleteUser(id);
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.OK.value(), "User Delete Successfully"), HttpStatus.OK);

    }

}
