package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;

@Service
public class TodoService {
    
    @Autowired
    private TodoRepository todoRepository;

    public List<Todo> getAll(){
        return todoRepository.findAll();
    }

    public Todo create(Todo todo){
        return todoRepository.save(todo);
    }

    public Todo update(Long id, Todo newTodo){
        Todo todo = todoRepository.findById(id).orElseThrow();
        todo.setTitle(newTodo.getTitle());
        todo.setDone(newTodo.isDone());
        return todoRepository.save(todo);
    }

    public void delete(Long id){
        todoRepository.deleteById(id);
    }
}
