package com.example.blogapp.service;

import com.example.blogapp.bean.UserConfig;
import com.example.blogapp.user.UsersService;

public class UserService {

    UserConfig userConfig;

    public  UserService(UserConfig userConfig){
        this.userConfig = userConfig;
    }

}
