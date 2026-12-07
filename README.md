# Bài tập Lập Trình Web — Spring Boot 3 RESTful API, Swagger 3 & AJAX CRUD

Repository 1 thực hiện đầy đủ **Mục 2, Mục 3 và Mục 4** theo yêu cầu đề bài ngày **07/12/2026**.

## 1. Công nghệ sử dụng

- **Java 21** & **Spring Boot 3.4.5**
- **Spring Data JPA** + **H2 Database** (mặc định chạy ngay không cần cài SQL Server; hỗ trợ profile `sqlserver`)
- **Springdoc OpenAPI 3 (Swagger 3)** (`springdoc-openapi-starter-webmvc-ui` 2.8.8)
- **Thymeleaf + Bootstrap 5 + jQuery AJAX** (Render dữ liệu từ RESTful API & thao tác CRUD qua Modal)
- **Multipart File Upload** (`IStorageService`, `FileSystemStorageServiceImpl`)

## 2. Chức năng đã hoàn thiện

### Mục 2 & Mục 3: RESTful API + Upload File + Swagger 3
- Xây dựng Entity `Category` và `Product` (quan hệ `@OneToMany` / `@ManyToOne`).
- Xây dựng `Response` chuẩn hóa JSON (`status`, `message`, `body`).
- Cấu hình `StorageProperties` & `FileSystemStorageServiceImpl` lưu/phục vụ file upload.
- Cấu hình **Swagger 3 / OpenAPI 3** tại `/swagger-ui/index.html`.

### Mục 4: RESTful API & AJAX CRUD cho Category và Product
| Nhóm | Method | Endpoint | Mô tả |
|---|---|---|---|
| **Category** | `GET` | `/api/category` | Lấy toàn bộ danh mục |
| **Category** | `POST` | `/api/category/getCategory?id=` | Lấy chi tiết 1 danh mục |
| **Category** | `POST` | `/api/category/addCategory` | Thêm danh mục + upload icon (`multipart/form-data`) |
| **Category** | `PUT` | `/api/category/updateCategory` | Cập nhật danh mục + icon (`multipart/form-data`) |
| **Category** | `DELETE` | `/api/category/deleteCategory?categoryId=` | Xóa danh mục |
| **Product** | `GET` | `/api/product` | Lấy toàn bộ sản phẩm |
| **Product** | `POST` | `/api/product/getProduct?id=` | Lấy chi tiết 1 sản phẩm |
| **Product** | `POST` | `/api/product/addProduct` | Thêm sản phẩm + upload ảnh (`multipart/form-data`) |
| **Product** | `PUT` | `/api/product/updateProduct` | Cập nhật sản phẩm + ảnh (`multipart/form-data`) |
| **Product** | `DELETE` | `/api/product/deleteProduct?productId=` | Xóa sản phẩm |

## 3. Hướng dẫn chạy & kiểm thử

### Chạy ứng dụng (H2 mặc định)
```bash
./mvnw spring-boot:run
```
Sau khi chạy, truy cập:
- **Trang chủ**: `http://localhost:8082/`
- **Quản lý Category (AJAX)**: `http://localhost:8082/categories`
- **Quản lý Product (AJAX)**: `http://localhost:8082/products`
- **Swagger 3 UI**: `http://localhost:8082/swagger-ui/index.html`
- **H2 Console**: `http://localhost:8082/h2-console`

### Chạy với SQL Server
Chỉnh thông tin kết nối trong `src/main/resources/application-sqlserver.properties`, sau đó chạy:
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=sqlserver"
```

### Chạy kiểm thử tự động
```bash
./mvnw test
```

---
**Sinh viên thực hiện**: Trương Gia Kiệt (`24110032`) — Môn Lập Trình Web (`WEBPR330479`) — HCMUTE
