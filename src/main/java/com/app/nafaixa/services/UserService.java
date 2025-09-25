package com.app.nafaixa.services;

import com.app.nafaixa.dtos.UserRequest;
import com.app.nafaixa.entities.User;
import com.app.nafaixa.exceptions.custom.NotFoundException;
import com.app.nafaixa.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void save(UserRequest userRequest){
        User user = new User();
        user.setName(userRequest.name());
        user.setEmail(userRequest.email());
        user.setPassword(userRequest.password());
        this.userRepository.save(user);
    }

    public List<User> findAll(){
        return this.userRepository.findAll();
    }

    public User findByEmail(String email){
        return this.userRepository.findByEmail(email).orElseThrow(()-> new NotFoundException("usuario nao encontrado"));
    }
}
