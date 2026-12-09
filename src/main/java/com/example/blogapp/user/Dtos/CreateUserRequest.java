package com.example.blogapp.user.Dtos;

import lombok.*;

@Data
@Setter(AccessLevel.NONE)
//@Getter
public class CreateUserRequest {
    @NonNull
    String username;
    @NonNull
    String password;
    @NonNull
    String email;

}
