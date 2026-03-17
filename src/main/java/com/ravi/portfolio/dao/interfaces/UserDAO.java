package com.ravi.portfolio.dao.interfaces;

import com.ravi.portfolio.entity.User;

public interface UserDAO {
    User findByUserName(String userName);
}
