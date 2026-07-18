package com.useraccount.service;

import com.useraccount.entity.UserPrincipal;
import com.useraccount.entity.Users;
import com.useraccount.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {

        final Users users = userRepository.findByUserName(username);
        if(users == null){
            System.out.println("User not found");
            throw  new UsernameNotFoundException("User not found");
        }

        return new UserPrincipal(users);
    }
}
