# spring-todo

Spring 学習用の最小 Spring Boot アプリです。  
Kotlin + Spring Boot で、REST API / Logging / AOP を最小構成で確認しました。

## この学習で確認したこと

- Spring Boot アプリの作成と起動
- Controller / Service / Repository の役割分離
- REST API の最小実装
- Logging の追加とログレベル設定
- AOP による共通処理の差し込み

## 動作確認した API

### GET /hello
最小の疎通確認用エンドポイント

### GET /todos
Todo 一覧を返すエンドポイント

返却例:

```json
["Springを触る","AOPを学ぶ"]
```

## 構成

- `HelloController`
    - `GET /hello` を受ける Controller
- `TodoController`
    - `GET /todos` を受ける Controller
- `TodoService`
    - Todo 一覧取得の処理本体
- `TodoRepository`
    - Todo データ取得担当
- `LoggingAspect`
    - `TodoService.getTodos()` の前後で AOP ログを出す Aspect

## Logging

`TodoService` に以下のログを追加して確認した。

- `logger.debug("debug: entering getTodos")`
- `logger.info("getTodos called")`

`application.properties` には以下を設定した。

```properties
logging.level.com.example.springtodo=DEBUG
```

これにより、アプリ配下の DEBUG / INFO ログが出力されることを確認した。

## AOP

`LoggingAspect` で以下を確認した。

- `@Before`
- `@After`

対象:

- `TodoService.getTodos()`

`/todos` 実行時に、以下の順でログが出ることを確認した。

- `AOP before: getTodos`
- `debug: entering getTodos`
- `getTodos called`
- `AOP after: getTodos`

## 学習メモ

今回の学習では、実務レベルの完成度よりも、Spring(2) のスキルマップ達成を優先した。  
そのため、DB や認証は入れず、最小の REST API と Logging / AOP の確認に絞った。

## いま説明できること

- Spring Boot は組み込み Tomcat で Web アプリを起動できる
- Controller は HTTP の入口
- Service は処理の中身
- Repository はデータ取得担当
- Logging は logger と設定ファイルで制御できる
- AOP は本体処理の外から共通処理を差し込める
