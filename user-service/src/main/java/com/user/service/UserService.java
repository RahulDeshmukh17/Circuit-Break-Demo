package com.user.service;

import com.user.entity.UserDetails;

import java.util.List;

public interface UserService {

    List<UserDetails> findAllUserDetails();
    UserDetails createUser(UserDetails userDetails);
    UserDetails getUserDetails(Long id);

}
