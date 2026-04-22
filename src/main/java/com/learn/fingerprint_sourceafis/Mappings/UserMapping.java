package com.learn.fingerprint_sourceafis.Mappings;

import com.learn.fingerprint_sourceafis.Dtos.Requests.User.UserRequest;
import com.learn.fingerprint_sourceafis.Dtos.Responses.UserResponse;
import com.learn.fingerprint_sourceafis.Models.UserModel;

public class UserMapping {

    public static void mappingUserRes(UserModel userModel, UserResponse userResponse){
        userResponse.setUsername(userModel.getUsername());
        userResponse.setAge(userModel.getAge());
        userResponse.setAddress(userModel.getAddress());
    }

    public static void mappingUserCreate(UserModel userModel, UserRequest userRequest){
        userModel.setUsername(userRequest.getUsername());
        userModel.setAge(userRequest.getAge());
        userModel.setAddress(userRequest.getAddress());
    }

}
