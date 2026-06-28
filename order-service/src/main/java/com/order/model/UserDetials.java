package com.order.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDetials {

    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String location;

}
