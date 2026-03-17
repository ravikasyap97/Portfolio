package com.ravi.portfolio.service.interfaces;

import java.util.List;

import com.ravi.portfolio.entity.Message;

public interface MessageService {
    List<Message> getAllMessages();

    Message findByEmail(String theEmail);

    Message save(Message message);

    void deleteById(Integer id);
}
