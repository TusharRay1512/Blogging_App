package com.example.blogapp.user;


import com.example.blogapp.user.Dtos.CreateUserRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Service;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class UserServiceTests {
   @Autowired
    UsersService usersService;
    @Test
    void can_create_users(){
    var user =     usersService.creatUser(new CreateUserRequest(
                "tushar",
                "123456",
                "123@gmail.com"
        ));
    }

//    Assertions.assertbo  null
}
