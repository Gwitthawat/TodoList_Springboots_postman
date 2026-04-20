package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Todo;
import com.example.demo.service.TodoService;

@RestController
@RequestMapping("/api/todos")
public class Todocontroller {
    @Autowired
    private TodoService todoService;

    @GetMapping
    public List<Todo> getAll(){
        return todoService.getAll();
    }

    @PostMapping
    public Todo create(@RequestBody Todo todo){
        return todoService.create(todo);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id,@RequestBody Todo todo){
        return todoService.update(id,todo);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id){
        todoService.delete(id);
    }
}
