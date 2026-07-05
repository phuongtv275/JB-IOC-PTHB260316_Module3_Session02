# Thiết kế RESTful API quản lý Task và User

## Quy ước chung
- Dùng danh từ số nhiều cho tài nguyên: `/tasks`, `/users`.
- Dữ liệu gửi và nhận ở dạng JSON.
- `assignedTo` trong `Task` là `id` của `User`.

## User API
| Method | Endpoint | Mục đích | Status |
| --- | --- | --- | --- |
| GET | `/users` | Lấy toàn bộ người dùng | 200 |
| POST | `/users` | Tạo người dùng mới | 201 |
| PATCH | `/users/{id}/role` | Cập nhật vai trò của người dùng | 200, 404 |
| DELETE | `/users/{id}` | Xóa người dùng | 204, 404 |

## Task API
| Method | Endpoint | Mục đích | Status |
| --- | --- | --- | --- |
| GET | `/tasks` | Lấy toàn bộ công việc | 200 |
| POST | `/tasks` | Tạo công việc mới | 201, 400 |
| PATCH | `/tasks/{id}/status` | Cập nhật trạng thái công việc | 200, 404 |
| DELETE | `/tasks/{id}` | Xóa công việc | 204, 404 |
| GET | `/tasks?priority=high` | Tìm công việc có độ ưu tiên `high` | 200 |

## API liên kết User và Task
| Method | Endpoint | Mục đích | Status |
| --- | --- | --- | --- |
| GET | `/users/{id}/tasks` | Liệt kê toàn bộ công việc của một người dùng | 200, 404 |
| GET | `/users/1/tasks?priority=high` | Liệt kê công việc `high` của user có id là 1 | 200, 404 |
| PATCH | `/tasks/{taskId}/assignee/{userId}` | Gắn công việc cho người dùng | 200, 400, 404 |
