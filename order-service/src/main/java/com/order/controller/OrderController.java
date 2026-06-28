package com.order.controller;


import com.order.model.UserResponse;
import com.order.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Autowired
    private UserService userService;

    @GetMapping("/placeOrder/{userId}")
    public ResponseEntity<String> placeOrder(@PathVariable Long userId) {
        UserResponse userResponse = userService.getUserDetails(userId);
        if((userResponse.getErrorMessage() != null)
                && userResponse.getErrorMessage().contains("User Service Temporarily Available. ")){
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("User Service Temporarily Available. Please try again later ");
        }
        return ResponseEntity.status(HttpStatus.OK)
                .body("Order Placed Successfully for User : " + userResponse.getUserDetails().getFirstName());
    }
}
