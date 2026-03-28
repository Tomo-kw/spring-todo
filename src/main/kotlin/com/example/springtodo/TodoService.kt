package com.example.springtodo

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class TodoService(
    private val todoRepository: TodoRepository
) {

    private val logger = LoggerFactory.getLogger(TodoService::class.java)
    fun getTodos(): List<String> {
        logger.debug("debug: entering getTodos")
        logger.info("getTodos called")
        return todoRepository.findAll()
    }
}