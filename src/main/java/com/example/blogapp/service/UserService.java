package com.example.blogapp.service;

import com.example.blogapp.bean.UserConfig;
import com.example.blogapp.user.UsersService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    UserConfig userConfig;
//
//    public  UserService(UserConfig userConfig){
//        this.userConfig = userConfig;
//    }


    @Getter
    @Setter
    @AllArgsConstructor
    public class User{
        private String name;
        private int age;
        private String address;
    }

    private User user;

    public UserService(){
        user = new User("Tushar",24,"Ghar");
    }
    public void login(){
        System.out.println("Logged User In");
    }

    public void logout() throws Exception {
        System.out.println("Logging user out");
        throw new Exception("unable to logout user");
    }

}
