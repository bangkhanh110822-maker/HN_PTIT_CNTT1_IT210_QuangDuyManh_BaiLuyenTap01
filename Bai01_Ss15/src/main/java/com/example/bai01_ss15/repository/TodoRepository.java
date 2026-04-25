package com.example.bai01_ss15.repository;

import com.example.bai01_ss15.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}

