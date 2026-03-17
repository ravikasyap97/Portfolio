package com.ravi.portfolio.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ravi.portfolio.dao.interfaces.UserDAO;
import com.ravi.portfolio.entity.User;

@Repository
public class UserDAOImpl implements UserDAO {
    private EntityManager entityManager;

    @Autowired
    public UserDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public User findByUserName(String userName) {
        TypedQuery<User> query = entityManager.createQuery("FROM User WHERE userName=:userName and enabled=true", User.class);

        query.setParameter("userName", userName);

        User foundUser;
        try{
            foundUser = query.getSingleResult();
        }catch(Exception e){
            foundUser = null;
        }

        return foundUser;
    }
}
