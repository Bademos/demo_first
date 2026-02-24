package com.example.demo_first.repositories;

import com.example.demo_first.models.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByTextContaining(String keyword);

    List<Message> findTop10ByOrderByCreatedAtDesc();


}
