package com.example.todo.controller;

import com.example.todo.dto.ToDoRequestdto;
import com.example.todo.dto.ToDoResponsedto;
import com.example.todo.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
public class ToDoController {
    private final ToDoService toDoService;

    @PostMapping("/addNewTask")
    public ToDoResponsedto create(@RequestBody ToDoRequestdto request) {
        return toDoService.createTask(request);
    }

    @GetMapping("/myTasks")
    public List<ToDoResponsedto> getAll() {
        return toDoService.getAllTask();
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        toDoService.deleteTask(id);
        return "Task deleted successfully with ID: " + id;
    }
}
