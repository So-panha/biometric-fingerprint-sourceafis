package com.learn.fingerprint_sourceafis.Services;

import com.learn.fingerprint_sourceafis.Dtos.Requests.User.UserRequest;
import com.learn.fingerprint_sourceafis.Dtos.Responses.UserResponse;

public interface UserService {
    UserResponse getUserById(Integer id);
    void createUser(UserRequest userRequest);
}
