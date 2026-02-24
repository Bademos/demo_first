package com.example.demo_first.controllers;

import com.example.demo_first.models.Message;
import com.example.demo_first.services.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @PostMapping
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        Message toSave = messageService.saveMessage(message.getText());
        return new ResponseEntity<>(toSave, HttpStatus.CREATED);
    }



    @GetMapping
    public List<Message> getAllMessages() {
        return messageService.getAllMessages();
    }


    @GetMapping("/{id}")
    public  Message getById(@PathVariable Long id) {
        return messageService.getMessageById(id).orElseGet(() -> {
            return new Message("Меня нет, вы ощиблись");
        });

    }

    @GetMapping("/search")
    List<Message> searchMessage(@RequestParam String q) {
        return messageService.searchMessages(q);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Message> updateMessage(
            @PathVariable Long id,
            @RequestBody Message message) {
        try {
            Message updated = messageService.updateMessage(id, message.getText());
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.noContent().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }





}
