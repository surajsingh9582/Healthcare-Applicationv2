package com.healthcare.services;

import com.healthcare.models.UsersEntity;
import com.healthcare.repository.UsersEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {
    private final UsersEntityRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsersEntity users=repository.findByEmail(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
        List<GrantedAuthority> authorityList=users.getRoles().stream()
                .map((role -> new SimpleGrantedAuthority(role.getRoles())))
                .collect(Collectors.toList());
        return new User(users.getEmail(),users.getPassword(),authorityList);
    }
}
