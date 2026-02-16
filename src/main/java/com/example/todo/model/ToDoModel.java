package com.example.todo.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "todo")
@Builder
public class ToDoModel {
    @Id
    private String id;
    private String task;
    private String description;
    private boolean completed;

}
