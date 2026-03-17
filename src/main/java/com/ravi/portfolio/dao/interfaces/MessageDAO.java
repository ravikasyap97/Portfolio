package com.ravi.portfolio.dao.interfaces;

import java.util.List;

import com.ravi.portfolio.entity.Message;

public interface MessageDAO {
    List<Message> getAllMessages();

    Message findByEmail(String theEmail);

    Message save(Message message);

    void deleteById(Integer id);
}
