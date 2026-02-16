package com.example.todo.repository;

import com.example.todo.model.ToDoModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ToDoRepository extends MongoRepository<ToDoModel, String> {
    Optional<ToDoModel> findByTask(String task);
    List<ToDoModel> findByCompleted(boolean completed);
}
