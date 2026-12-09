package com.example.blogapp.user.Dtos;

import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
@Data
@Getter
public class LoginUserRequest {

    @NonNull
    String username;
    @NonNull
    String password;


}
