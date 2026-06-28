package com.user.service;


import com.user.entity.UserDetails;
import com.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDetails> findAllUserDetails() {
        return userRepository.findAll();
    }

    @Override
    public UserDetails createUser(UserDetails userDetails) {
        return userRepository.save(userDetails);
    }

    @Override
    public UserDetails getUserDetails(Long id) {
        UserDetails userDetails = null;
        Optional<UserDetails> user = userRepository.findById(id);
        if (user.isPresent()) {
            userDetails = user.get();
        }
        return userDetails;
    }
}
