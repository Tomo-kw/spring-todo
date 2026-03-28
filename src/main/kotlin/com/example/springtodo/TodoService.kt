package com.example.springtodo

import org.springframework.stereotype.Service

@Service
class TodoService(
    private val todoRepository: TodoRepository
) {

    fun getTodos(): List<String> {
        return todoRepository.findAll()
    }
}