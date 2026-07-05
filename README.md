# Session02 - Task Management API

Ứng dụng Spring Boot REST API quản lý `User` và `Task`, dùng dữ liệu giả lập trong RAM để thực hành kiến trúc phân tầng, RESTful API, DTO, validation và xử lý exception tập trung.

## Công nghệ sử dụng

- Java 17
- Spring Boot 4.1.0
- Spring Web
- Spring Validation
- Maven Wrapper
- Postman để kiểm thử API

## Chức năng chính

- Quản lý User:
  - Lấy danh sách user
  - Tìm user theo id
  - Tạo user
  - Cập nhật user
  - Cập nhật role
  - Xóa user
- Quản lý Task:
  - Lấy danh sách task
  - Lọc task theo `search` và `priority`
  - Tạo task và kiểm tra `assignedTo` phải tồn tại
  - Cập nhật task
  - Cập nhật status
  - Gắn task cho user
  - Xóa task
- Xử lý lỗi:
  - `400 Bad Request` cho dữ liệu không hợp lệ
  - `404 Not Found` cho tài nguyên không tồn tại

## Cấu trúc project

```text
Session02
├── design.md
├── pom.xml
├── README.md
├── postman
│   └── Session02_TaskManagement.postman_collection.json
└── src
    ├── main
    │   ├── java/com/example/taskmanagement
    │   │   ├── Session02Application.java
    │   │   ├── controller
    │   │   │   ├── TaskController.java
    │   │   │   └── UserController.java
    │   │   ├── dto
    │   │   │   ├── request
    │   │   │   │   ├── RoleUpdateRequest.java
    │   │   │   │   ├── TaskRequest.java
    │   │   │   │   ├── TaskStatusUpdateRequest.java
    │   │   │   │   └── UserRequest.java
    │   │   │   └── response
    │   │   │       ├── ErrorResponse.java
    │   │   │       ├── TaskResponse.java
    │   │   │       └── UserResponse.java
    │   │   ├── exception
    │   │   │   ├── BadRequestException.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── ResourceNotFoundException.java
    │   │   ├── mapper
    │   │   │   ├── TaskMapper.java
    │   │   │   └── UserMapper.java
    │   │   ├── model
    │   │   │   ├── Task.java
    │   │   │   └── User.java
    │   │   ├── repository
    │   │   │   ├── TaskRepository.java
    │   │   │   ├── UserRepository.java
    │   │   │   └── impl
    │   │   │       ├── InMemoryTaskRepository.java
    │   │   │       └── InMemoryUserRepository.java
    │   │   └── service
    │   │       ├── TaskService.java
    │   │       ├── UserService.java
    │   │       └── impl
    │   │           ├── TaskServiceImpl.java
    │   │           └── UserServiceImpl.java
    │   └── resources
    │       └── application.properties
    └── test
        └── java/com/example/taskmanagement
            └── Session02ApplicationTests.java
```

## Chạy project

Yêu cầu máy có JDK đầy đủ, không chỉ JRE.

```bash
./mvnw spring-boot:run
```

API chạy mặc định tại:

```text
http://localhost:8080
```

## Kiểm thử bằng Postman

File collection đã được chuẩn bị tại:

```text
postman/Session02_TaskManagement.postman_collection.json
```

Cách dùng:

1. Mở Postman.
2. Chọn `Import`.
3. Chọn file `Session02_TaskManagement.postman_collection.json`.
4. Chạy project Spring Boot.
5. Run collection theo thứ tự từ trên xuống.

Collection dùng biến:

```text
baseUrl = http://localhost:8080
```

## Chạy test tự động

```bash
./mvnw test
```

Nếu gặp lỗi compiler như `release version 17 not supported`, hãy kiểm tra lại JDK:

```bash
java -version
javac -version
```

Máy cần có `javac` và JDK tương thích Java 17 trở lên.
