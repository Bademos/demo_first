package com.example.demo_first.services;

import com.example.demo_first.models.Message;
import com.example.demo_first.repositories.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    @Autowired
    private MessageRepository messageRepository;

    @Transactional
    public Message saveMessage(String text) {
        Message message = new Message(text);
        return messageRepository.save(message);
    }

    public List<Message> searchMessages(String keyword) {
        return messageRepository.findByTextContaining(keyword);
    }

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public Optional<Message> getMessageById(Long id) {
        return messageRepository.findById(id);
    }

    @Transactional
    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }

    @Transactional
    public Message updateMessage(Long id, String text) {
        Message message = messageRepository.findById(id).orElseThrow(() -> new RuntimeException("Warning! Wrong id"));

        message.setText(text);
        return messageRepository.save(message);
    }


}
