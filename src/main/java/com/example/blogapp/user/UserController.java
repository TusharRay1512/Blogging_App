package com.example.blogapp.user;


import com.example.blogapp.articles.Dtos.CreateArticlesRequest;
import com.example.blogapp.commons.Dtos.ErrorResponse;
import com.example.blogapp.security.JwtService;
import com.example.blogapp.user.Dtos.CreateUserRequest;
import com.example.blogapp.user.Dtos.CreateUserResponse;
import com.example.blogapp.user.Dtos.LoginUserRequest;
import org.hibernate.annotations.NotFound;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UsersService usersService;
    private final ModelMapper modelMapper;
    private  final JwtService jwtService;
    public UserController(UsersService usersService, ModelMapper modelMapper, JwtService jwtService) {
        this.usersService = usersService;
        this.modelMapper = modelMapper;
        this.jwtService = jwtService;
    }

    @GetMapping("")
    String getUsers(){
        return "Users";
    }

    @PostMapping("/signUp")
    ResponseEntity<CreateUserResponse> signupUser(@RequestBody CreateUserRequest dto){
        System.out.println("REQUEST USERNAME: " + dto.getUsername());
        System.out.println("REQUEST EMAIL: " + dto.getEmail());

        UserEntity user = usersService.creatUser(dto);

        System.out.println("SAVED ID: " + user.getId());
        System.out.println("SAVED USERNAME: " + user.getUsername());
        System.out.println("SAVED EMAIL: " + user.getEmail());

        URI savedUser = URI.create("/users/" + user.getId());

        CreateUserResponse response = modelMapper.map(user, CreateUserResponse.class);
        response.setToken(jwtService.createJwt(response.getId()));
        System.out.println("RESPONSE USERNAME: " + response.getUsername());
        System.out.println("RESPONSE EMAIL: " + response.getEmail());
//      URI savedUser = URI.create("/users/" + user.getId());
      return  ResponseEntity.created(savedUser).body(response);
    }

    @PostMapping("/login")
    ResponseEntity<CreateUserResponse> loginUser(@RequestBody LoginUserRequest dto){
        UserEntity savedUser = usersService.loginUser(dto.getUsername(), dto.getUsername());
        CreateUserResponse response =
                modelMapper.map(savedUser, CreateUserResponse.class);
        response.setToken(jwtService.createJwt(response.getId()));
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler({UsersService.UserNotFoundException.class,
            UsersService.InvalidCredentialException.class
    })
    ResponseEntity<ErrorResponse> handlUserException(Exception ex){
    String message;
    HttpStatus status;
        if(ex instanceof  UsersService.UserNotFoundException){
        message = ex.getMessage();
        status = HttpStatus.NOT_FOUND;
        }
        else if(ex instanceof  UsersService.InvalidCredentialException){
            message = ex.getMessage();
            status = HttpStatus.UNAUTHORIZED;
        }
        else{
            message = "Something went wrong";
            status = HttpStatus.INTERNAL_SERVER_ERROR;

        }
//        if(ex instanceof  UsersService.UserNotFoundException){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body( ErrorResponse.builder().message(ex.getMessage()).build());
//        }

//        ErrorResponse internalServerError =  ErrorResponse.builder().message("Something went wrong").build();

        ErrorResponse response =  ErrorResponse.builder().message(message).build();

        return ResponseEntity.status(status).body(response);
    }




}
