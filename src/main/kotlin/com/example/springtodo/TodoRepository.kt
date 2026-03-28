package com.example.springtodo

import org.springframework.stereotype.Repository

@Repository
class TodoRepository {

    fun findAll(): List<String> {
        return listOf("Springを触る","AOPを学ぶ")
    }
}