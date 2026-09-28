package com.example.blogapp.user;


import com.example.blogapp.user.Dtos.CreateUserRequest;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
    private final UserRepository userRepository;

    public UsersService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity creatUser(CreateUserRequest dto ){
        var newUser = UserEntity.builder().username(dto.getUsername()).email(dto.getEmail()).build();
        return  userRepository.save(newUser);

    }

    public UserEntity getUserByUsername(String username){
        return userRepository.finByUsername(username);
    }

    public UserEntity getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public UserEntity loginUser(String username,String password){
        var user = userRepository.finByUsername(username);
        if(user == null){
            throw new UserNotFoundException(username);
        }
        return user;
    }

    public static class UserNotFoundException extends IllegalArgumentException {
        public UserNotFoundException(String Username){
            super("User "+ Username + " not found");
        }
        public UserNotFoundException(Long id){
            super("User id  "+ id + " not found");
        }
    }

}
