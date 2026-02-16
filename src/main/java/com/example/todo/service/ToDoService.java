package com.example.todo.service;

import com.example.todo.dto.ToDoRequestdto;
import com.example.todo.dto.ToDoResponsedto;
import com.example.todo.model.ToDoModel;
import com.example.todo.repository.ToDoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ToDoService {
    private final ToDoRepository Repo;

//    CREATE
    public ToDoResponsedto createTask(ToDoRequestdto request){
        ToDoModel task = ToDoModel.builder()
                .task(request.getTask())
                .description(request.getDescription())
                .completed(request.isCompleted())
                .build();
        return mapToResponse(Repo.save(task));
    }

//    READ
    public List<ToDoResponsedto> getAllTask() {
        return Repo.findAll().stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    // DELETE
    public void deleteTask(String id) {
        Repo.deleteById(id);
    }

    private ToDoResponsedto mapToResponse(ToDoModel model) {
        return ToDoResponsedto.builder()
                .id(model.getId())
                .task(model.getTask())
                .description(model.getDescription())
                .completed(model.isCompleted())
                .build();
    }




}
