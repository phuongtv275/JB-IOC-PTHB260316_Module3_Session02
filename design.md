# Thiết kế RESTful API quản lý Task và User

## Quy ước chung
- Dùng danh từ số nhiều cho tài nguyên: `/tasks`, `/users`.
- Dữ liệu gửi và nhận ở dạng JSON.
- `assignedTo` trong `Task` là `id` của `User`.

## Kiến trúc áp dụng
- Controller chỉ nhận request, gọi service và trả HTTP response.
- DTO tách dữ liệu API khỏi model nội bộ.
- Mapper chịu trách nhiệm chuyển đổi giữa DTO và model.
- Service Interface định nghĩa nghiệp vụ, Service Impl xử lý logic.
- Repository Interface định nghĩa thao tác dữ liệu, InMemory Repository lưu dữ liệu giả lập.
- Validation dùng Jakarta Bean Validation với `@Valid`.
- Exception Handler tập trung xử lý lỗi `400 Bad Request` và `404 Not Found`.

## User API
| Method | Endpoint | Mục đích | Status |
| --- | --- | --- | --- |
| GET | `/users` | Lấy toàn bộ người dùng | 200 |
| GET | `/users/{id}` | Tìm người dùng theo id | 200, 404 |
| POST | `/users` | Tạo người dùng mới | 201 |
| PUT | `/users/{id}` | Cập nhật thông tin người dùng | 200, 404 |
| PATCH | `/users/{id}/role` | Cập nhật vai trò người dùng | 200, 404 |
| DELETE | `/users/{id}` | Xóa người dùng | 204, 404 |

## Task API
| Method | Endpoint | Mục đích | Status |
| --- | --- | --- | --- |
| GET | `/tasks` | Lấy toàn bộ công việc | 200 |
| GET | `/tasks?search=abc` | Lọc công việc theo tiêu đề chứa `abc` | 200 |
| GET | `/tasks?priority=high` | Lọc công việc có độ ưu tiên `high` | 200 |
| POST | `/tasks` | Tạo công việc và gắn cho user qua `assignedTo` | 201, 400 |
| PUT | `/tasks/{id}` | Cập nhật toàn bộ công việc | 200, 404 |
| PATCH | `/tasks/{id}/status` | Cập nhật trạng thái công việc | 200, 404 |
| DELETE | `/tasks/{id}` | Xóa công việc | 204, 404 |

## API liên kết User và Task
| Method | Endpoint | Mục đích | Status |
| --- | --- | --- | --- |
| GET | `/users/{id}/tasks` | Liệt kê toàn bộ công việc của một người dùng | 200 |
| GET | `/users/1/tasks?priority=high` | Liệt kê công việc `high` của user có id là 1 | 200 |
| PATCH | `/tasks/{taskId}/assignee/{userId}` | Gắn công việc cho người dùng | 200, 400, 404 |
