package com.healthcare.services;

import com.healthcare.dto.usersDto.userRequest;
import com.healthcare.dto.usersDto.userResponse;
import com.healthcare.models.Roles;
import com.healthcare.models.UsersEntity;
import com.healthcare.repository.RolesRepository;
import com.healthcare.repository.UsersEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class CustomRegister {
    private final UsersEntityRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final RolesRepository rolesRepository;
    public String register(userRequest request){
        if(repository.existsByEmail(request.getEmail())){
            return "User is already exist";
        }
        UsersEntity users=new UsersEntity();
        users.setEmail(request.getEmail());
        users.setPassword(passwordEncoder.encode(request.getPassword()));
        Roles roles=rolesRepository.findByRoles("ROLE_USER");
        users.setRoles(Set.of(roles));
        repository.save(users);
        return "Successfully Id Created";
    }
}
