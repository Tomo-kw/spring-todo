package com.example.springtodo

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class TodoController(
    private val todoService: TodoService
) {
    @GetMapping("/todos")
    fun getTodos(): List<String> {
        return todoService.getTodos()
    }
}