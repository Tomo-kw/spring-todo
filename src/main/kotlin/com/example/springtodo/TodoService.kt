package com.example.springtodo

import org.springframework.stereotype.Service

@Service
class TodoService {

    fun getTodos(): List<String> {
        return listOf("Springを触る", "AOPを学ぶ")
    }
}