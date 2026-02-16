package com.example.todo.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ToDoResponsedto {
    private String id;
    private String task;
    private String description;
    private boolean completed;
}
