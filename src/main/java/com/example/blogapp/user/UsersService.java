package com.example.blogapp.user;


import com.example.blogapp.security.JwtService;
import com.example.blogapp.user.Dtos.CreateUserRequest;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;


    public UsersService(UserRepository userRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;

    }

    public UserEntity creatUser(CreateUserRequest dto ){
        var newUser = UserEntity.builder().username(dto.getUsername()).email(dto.getEmail()).build();
        newUser.setPassword(passwordEncoder.encode(dto.getPassword()));
        return  userRepository.save(newUser);

    }

    public UserEntity getUserByUsername(String username){
        return userRepository.findByUsername(username);
    }

    public UserEntity getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public UserEntity loginUser(String username,String password){
        var user = userRepository.findByUsername(username);
        if(user == null){
            throw new UserNotFoundException(username);
        }
         var passwordMatch = passwordEncoder.matches(password,user.getPassword());
        if(!passwordMatch) throw new InvalidCredentialException();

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

    public static class InvalidCredentialException extends  IllegalArgumentException{
        public InvalidCredentialException(){
            super("Invalid username or password exception ");
        }
    }

}
