package com.challenge.core.service;

import com.challenge.core.enums.EApplicationError;
import com.challenge.core.exception.CarUsersException;
import com.challenge.core.repository.UserRepository;
import com.challenge.core.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByLogin(username)
                .map(UserDetailsImpl::new)
                .orElseThrow(() -> new CarUsersException(EApplicationError.INVALID_USERNAME_PASSWORD));
    }
}
