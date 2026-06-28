package com.order.service;


import com.order.client.UserClient;
import com.order.model.UserDetials;
import com.order.model.UserResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserClient userClient;


    @CircuitBreaker(name = "userServiceCB", fallbackMethod = "fallBackGetUser")
    public UserResponse getUserDetails(Long userId) {
        UserResponse userResponse = new UserResponse();
        UserDetials userDetials = userClient.getUser(userId);
        if (userDetials != null) {
            userResponse.setUserDetails(userDetials);
            userResponse.setIsError(false);
        }
        return userResponse;
    }

    public UserResponse fallBackGetUser(Long userId, Throwable throwable) {
        UserResponse userResponse = new UserResponse();
        userResponse.setIsError(true);
        userResponse.setErrorMessage("User Service Temporarily Available. " + throwable.getMessage());
        return userResponse;
    }
}
