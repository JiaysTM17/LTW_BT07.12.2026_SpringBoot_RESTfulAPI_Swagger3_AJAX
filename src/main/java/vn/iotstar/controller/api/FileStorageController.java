package vn.iotstar.controller.api;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import vn.iotstar.service.IStorageService;

@RestController
@Tag(name = "File Storage", description = "Phục vụ tệp hình ảnh đã tải lên")
public class FileStorageController {

    private final IStorageService storageService;

    public FileStorageController(IStorageService storageService) {
        this.storageService = storageService;
    }

    @Operation(summary = "Tải ảnh theo tên file")
    @GetMapping({
            "/uploads/{filename:.+}",
            "/admin/categories/images/{filename:.+}",
            "/admin/products/images/{filename:.+}"
    })
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {
        Resource file = storageService.loadAsResource(filename);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getFilename() + "\"")
                .body(file);
    }
}
