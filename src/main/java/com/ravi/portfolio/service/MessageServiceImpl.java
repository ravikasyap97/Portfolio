package com.ravi.portfolio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ravi.portfolio.dao.interfaces.MessageDAO;
import com.ravi.portfolio.entity.Message;
import com.ravi.portfolio.service.interfaces.MessageService;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {
    private MessageDAO messageDAO;

    @Autowired
    public MessageServiceImpl(MessageDAO messageDAO) {
        this.messageDAO = messageDAO;
    }

    @Override
    public List<Message> getAllMessages() {
        return messageDAO.getAllMessages();
    }

    @Override
    public Message findByEmail(String theEmail) {

        Message foundMessage = messageDAO.findByEmail(theEmail);
        if(foundMessage == null)
            throw new RuntimeException("Experience details not found in database");
        else
            return foundMessage;
    }

    @Transactional
    @Override
    public Message save(Message message) {
        return messageDAO.save(message);
    }

    @Transactional
    @Override
    public void deleteById(Integer id) {
        messageDAO.deleteById(id);
    }
}
