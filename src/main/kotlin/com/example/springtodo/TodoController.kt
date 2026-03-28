package com.example.springtodo

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class TodoController {

    @GetMapping("/todos")
    fun getTodos(): List<String> {
        return listOf("Springを触る", "AOPを学ぶ")
    }
}