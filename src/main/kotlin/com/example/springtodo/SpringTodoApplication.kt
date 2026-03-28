package com.example.springtodo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

// Spring Boot の設定クラス。
// 自動設定を有効にし、このパッケージ配下のコンポーネントを探索する起点になる。
@SpringBootApplication
class SpringTodoApplication

// Spring Boot の起動入口。
// SpringTodoApplication を設定クラスとして読み込み、
// DI コンテナの作成や自動設定、組み込みサーバーの起動を行う。
fun main(args: Array<String>) {
    runApplication<SpringTodoApplication>(*args)
}
