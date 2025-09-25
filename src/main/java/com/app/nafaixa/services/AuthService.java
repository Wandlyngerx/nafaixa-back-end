package com.app.nafaixa.services;

import com.app.nafaixa.dtos.LoginRequest;
import com.app.nafaixa.dtos.LoginResponse;
import com.app.nafaixa.dtos.UserRequest;
import com.app.nafaixa.entities.User;
import com.app.nafaixa.exceptions.custom.LoginApiException;
import com.app.nafaixa.exceptions.custom.NotFoundException;
import com.app.nafaixa.infra.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;

    public void save(UserRequest userRequest){
        String passwordEncrypted = passwordEncoder.encode(userRequest.password());
        this.userService.save(new UserRequest(userRequest.name(),userRequest.email(),passwordEncrypted));
    }

    public LoginResponse login(LoginRequest loginRequest)  {
        User user;
        try{
             user = this.userService.findByEmail(loginRequest.email());
        }catch (NotFoundException e){
            throw new LoginApiException("email ou senha invalidos");
        }
        String token;

        if (!passwordEncoder.matches(loginRequest.password(), user.getPassword())){
            throw new LoginApiException("emial ou senha invalidos");
        }


        token = jwtService.generateToken(user);
        return new LoginResponse(token, user.getName());
    }
}
