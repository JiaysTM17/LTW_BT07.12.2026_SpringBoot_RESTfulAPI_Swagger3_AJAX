package vn.iotstar.controller.api;

import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import vn.iotstar.entity.Category;
import vn.iotstar.model.Response;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IStorageService;

@RestController
@RequestMapping(path = "/api/category")
@Tag(name = "Category API", description = "CRUD RESTful APIs cho quản lý Danh mục (Category)")
public class CategoryAPIController {

    private final ICategoryService categoryService;
    private final IStorageService storageService;

    public CategoryAPIController(ICategoryService categoryService, IStorageService storageService) {
        this.categoryService = categoryService;
        this.storageService = storageService;
    }

    @Operation(summary = "Lấy danh sách tất cả Category")
    @GetMapping
    public ResponseEntity<Response> getAllCategory() {
        return new ResponseEntity<>(new Response(true, "Thành công", categoryService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Lấy chi tiết 1 Category theo ID")
    @PostMapping(path = "/getCategory")
    public ResponseEntity<Response> getCategory(@Validated @RequestParam("id") Long id) {
        Optional<Category> category = categoryService.findById(id);
        if (category.isPresent()) {
            return new ResponseEntity<>(new Response(true, "Thành công", category.get()), HttpStatus.OK);
        }
        return new ResponseEntity<>(new Response(false, "Thất bại - Không tìm thấy Category", null),
                HttpStatus.NOT_FOUND);
    }

    @Operation(summary = "Thêm mới Category (hỗ trợ upload icon)")
    @PostMapping(path = "/addCategory", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Response> addCategory(
            @Validated @RequestParam("categoryName") String categoryName,
            @RequestParam(value = "icon", required = false) MultipartFile icon) {
        Optional<Category> optCategory = categoryService.findByCategoryName(categoryName);
        if (optCategory.isPresent()) {
            return new ResponseEntity<>(
                    new Response(false, "Category đã tồn tại trong hệ thống", optCategory.get()),
                    HttpStatus.BAD_REQUEST);
        }
        Category category = new Category();
        if (icon != null && !icon.isEmpty()) {
            String uuString = UUID.randomUUID().toString();
            category.setIcon(storageService.getStorageFilename(icon, uuString));
            storageService.store(icon, category.getIcon());
        }
        category.setCategoryName(categoryName);
        categoryService.save(category);
        return new ResponseEntity<>(new Response(true, "Thêm Thành công", category), HttpStatus.OK);
    }

    @Operation(summary = "Cập nhật Category theo ID (hỗ trợ upload icon mới)")
    @PutMapping(path = "/updateCategory", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Response> updateCategory(
            @Validated @RequestParam("categoryId") Long categoryId,
            @Validated @RequestParam("categoryName") String categoryName,
            @RequestParam(value = "icon", required = false) MultipartFile icon) {
        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Category", null),
                    HttpStatus.BAD_REQUEST);
        }
        Category existing = optCategory.get();
        if (icon != null && !icon.isEmpty()) {
            String uuString = UUID.randomUUID().toString();
            existing.setIcon(storageService.getStorageFilename(icon, uuString));
            storageService.store(icon, existing.getIcon());
        }
        existing.setCategoryName(categoryName);
        categoryService.save(existing);
        return new ResponseEntity<>(new Response(true, "Cập nhật Thành công", existing), HttpStatus.OK);
    }

    @Operation(summary = "Xóa Category theo ID")
    @DeleteMapping(path = "/deleteCategory")
    public ResponseEntity<Response> deleteCategory(@Validated @RequestParam("categoryId") Long categoryId) {
        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Category", null),
                    HttpStatus.BAD_REQUEST);
        }
        Category deleted = optCategory.get();
        categoryService.delete(deleted);
        return new ResponseEntity<>(new Response(true, "Xóa Thành công", deleted), HttpStatus.OK);
    }
}
