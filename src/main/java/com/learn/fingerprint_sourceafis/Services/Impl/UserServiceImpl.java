package com.learn.fingerprint_sourceafis.Services.Impl;

import com.learn.fingerprint_sourceafis.Dtos.Requests.User.UserRequest;
import com.learn.fingerprint_sourceafis.Dtos.Responses.UserResponse;
import com.learn.fingerprint_sourceafis.Exceptions.BadRequestExceptionCustom;
import com.learn.fingerprint_sourceafis.Exceptions.NotFoundExceptionCustom;
import com.learn.fingerprint_sourceafis.Mappings.UserMapping;
import com.learn.fingerprint_sourceafis.Models.UserModel;
import com.learn.fingerprint_sourceafis.Repositories.UserRepository;
import com.learn.fingerprint_sourceafis.Services.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserResponse getUserById(Integer id) {

        Optional<UserModel> userModel = userRepository.findById(id);
        if (userModel.isEmpty()){
            throw new NotFoundExceptionCustom("User not found!");
        }
        UserResponse userResponse = new UserResponse();
        UserMapping.mappingUserRes(userModel.get(), userResponse);
        return userResponse;

    }

    @Override
    @Transactional
    public void createUser(UserRequest userRequest) {

        try {

            UserModel userModel = new UserModel();
            UserMapping.mappingUserCreate(userModel, userRequest);
            UserModel userModelSave = userRepository.save(userModel);

        }
        catch (DataIntegrityViolationException ex){
            throw new BadRequestExceptionCustom(ex.getMessage());
        }


    }

}
