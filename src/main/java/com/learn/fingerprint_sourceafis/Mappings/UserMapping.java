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

    public static UserResponse mappingListUserRes(UserModel userModel){

        UserResponse userResponse = new UserResponse();
        mappingUserRes(userModel, userResponse);
        return userResponse;

    }

    public static void mappingUserCreate(UserModel userModel, UserRequest userRequest){
        userModel.setUsername(userRequest.getUsername());
        userModel.setAge(userRequest.getAge());
        userModel.setAddress(userRequest.getAddress());
    }

    public static void mappingUserUpdate(UserModel userModel, UserRequest userRequest){
        userModel.setUsername(userRequest.getUsername());
        userModel.setAge(userRequest.getAge());
        userModel.setAddress(userRequest.getAddress());
    }

}
