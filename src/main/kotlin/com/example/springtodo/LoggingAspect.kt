package com.example.springtodo

import org.aspectj.lang.annotation.After
import org.aspectj.lang.annotation.Aspect
import org.aspectj.lang.annotation.Before
import org.springframework.stereotype.Component

@Aspect
@Component
class LoggingAspect {
    @Before("execution(* com.example.springtodo.TodoService.getTodos(..))")
    fun beforeGetTodos() {
        println("AOP before: getTodos")
    }

    @After("execution(* com.example.springtodo.TodoService.getTodos(..))")
    fun afterGetTodos() {
        println("AOP after: getTodos")
    }
}
