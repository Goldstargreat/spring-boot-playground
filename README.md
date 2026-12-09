# spring-boot-playground

Spring Boot 3.x 기반으로 이것저것 실험하고 공부하는 연습용 프로젝트입니다.

## 기술 스택

| 구분 | 내용 |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.5.16 |
| Build | Gradle (Wrapper 포함) |
| Web | Spring Web (MVC), Thymeleaf |
| Data | Spring Data JPA, H2 (인메모리), MySQL Connector |
| 기타 | Lombok, Spring Boot DevTools |

## 실행 방법

### 요구 사항

- JDK 17 이상

### 실행

```bash
# macOS / Linux / Git Bash
./gradlew bootRun

# Windows (cmd, PowerShell)
gradlew.bat bootRun
```

실행 후 http://localhost:8080 으로 접속합니다.

### 빌드 및 테스트

```bash
./gradlew build   # 빌드 + 테스트
./gradlew test    # 테스트만
```

## H2 콘솔

앱을 실행한 상태에서 http://localhost:8080/h2-console 로 접속합니다.

| 항목 | 값 |
|---|---|
| JDBC URL | `jdbc:h2:mem:testdb` |
| User Name | `sa` |
| Password | (비워 둠) |

> 인메모리 DB라서 앱을 종료하면 데이터가 사라집니다.

## 프로젝트 구조

```
src
├── main
│   ├── java/com/example/demo
│   │   └── DemoApplication.java
│   └── resources
│       ├── application.properties
│       ├── static/
│       └── templates/
└── test
    └── java/com/example/demo
        └── DemoApplicationTests.java
```
