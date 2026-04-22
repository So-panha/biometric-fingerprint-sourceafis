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

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;



    @Override
    @Transactional
    public void createUser(UserRequest userRequest) {

        try {

            UserModel userModel = new UserModel();
            UserMapping.mappingUserCreate(userModel, userRequest);
            userRepository.save(userModel);

        }
        catch (DataIntegrityViolationException ex){
            throw new BadRequestExceptionCustom(ex.getMessage());
        }


    }


    @Override
    @Transactional
    public void updateUser(UserRequest userRequest, Integer id) {

        UserModel userModel = findUserById(id);
        try {

            UserMapping.mappingUserUpdate(userModel, userRequest);
            userRepository.save(userModel);

        }
        catch (DataIntegrityViolationException ex){
            throw new BadRequestExceptionCustom(ex.getMessage());
        }

    }

    @Override
    public List<UserResponse> getAllUsers() {

        List<UserModel> userModelList = userRepository.findAll();
        return userModelList.stream().map(UserMapping::mappingListUserRes).collect(Collectors.toList());

    }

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
    public void deleteUser(Integer id) {

        UserModel userModel = findUserById(id);
        try {

            userRepository.delete(userModel);

        }
        catch (DataIntegrityViolationException ex){
            throw new BadRequestExceptionCustom(ex.getMessage());
        }


    }


    private UserModel findUserById(Integer id){

        Optional<UserModel> userModel = userRepository.findById(id);
        if (userModel.isEmpty()){
            throw new NotFoundExceptionCustom("User not found!");
        }
        return userModel.get();

    }

}
