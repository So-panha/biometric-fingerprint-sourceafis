package com.learn.fingerprint_sourceafis.Services;

import com.learn.fingerprint_sourceafis.Dtos.Requests.User.UserRequest;
import com.learn.fingerprint_sourceafis.Dtos.Responses.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse getUserById(Integer id);
    void createUser(UserRequest userRequest);
    void deleteUser(Integer id);
    void updateUser(UserRequest userRequest, Integer id);
    List<UserResponse> getAllUsers();
}
