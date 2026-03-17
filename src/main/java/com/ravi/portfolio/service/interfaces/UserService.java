package com.ravi.portfolio.service.interfaces;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.ravi.portfolio.entity.User;

public interface UserService extends UserDetailsService {
    User findByUserName(String userName);
}
