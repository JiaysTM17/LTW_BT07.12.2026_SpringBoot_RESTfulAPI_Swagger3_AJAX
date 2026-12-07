package vn.iotstar;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class RestfulSwaggerAjaxApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoadsAndViewsRender() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().isOk());
        mockMvc.perform(get("/categories")).andExpect(status().isOk());
        mockMvc.perform(get("/products")).andExpect(status().isOk());
        mockMvc.perform(get("/v3/api-docs")).andExpect(status().isOk());
        mockMvc.perform(get("/swagger-ui/index.html")).andExpect(status().isOk());
    }

    @Test
    void categoryCrudLifecycleWorks() throws Exception {
        mockMvc.perform(get("/api/category"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body", hasSize(greaterThanOrEqualTo(4))));

        MockMultipartFile icon = new MockMultipartFile("icon", "test.png", "image/png", "fake-png".getBytes());
        MvcResult createRes = mockMvc.perform(multipart("/api/category/addCategory")
                        .file(icon)
                        .param("categoryName", "Test Category JUnit"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value("Test Category JUnit"))
                .andReturn();

        JsonNode created = objectMapper.readTree(createRes.getResponse().getContentAsString()).get("body");
        long id = created.get("categoryId").asLong();

        mockMvc.perform(post("/api/category/getCategory").param("id", String.valueOf(id)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.body.categoryName").value("Test Category JUnit"));

        mockMvc.perform(multipart("/api/category/updateCategory")
                        .param("categoryId", String.valueOf(id))
                        .param("categoryName", "Test Category Updated")
                        .with(req -> {
                            req.setMethod("PUT");
                            return req;
                        }))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.body.categoryName").value("Test Category Updated"));

        mockMvc.perform(delete("/api/category/deleteCategory").param("categoryId", String.valueOf(id)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));
    }

    @Test
    void productCrudLifecycleWorks() throws Exception {
        MvcResult catRes = mockMvc.perform(get("/api/category")).andReturn();
        long catId = objectMapper.readTree(catRes.getResponse().getContentAsString())
                .get("body").get(0).get("categoryId").asLong();

        MockMultipartFile imageFile = new MockMultipartFile("imageFile", "prod.jpg", "image/jpeg", "fake-jpg".getBytes());
        MvcResult createRes = mockMvc.perform(multipart("/api/product/addProduct")
                        .file(imageFile)
                        .param("productName", "Test Product JUnit")
                        .param("unitPrice", "1500000")
                        .param("discount", "10")
                        .param("description", "Mô tả kiểm thử")
                        .param("categoryId", String.valueOf(catId))
                        .param("quantity", "5")
                        .param("status", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.productName").value("Test Product JUnit"))
                .andReturn();

        long id = objectMapper.readTree(createRes.getResponse().getContentAsString())
                .get("body").get("productId").asLong();

        mockMvc.perform(multipart("/api/product/updateProduct")
                        .param("productId", String.valueOf(id))
                        .param("productName", "Test Product Updated")
                        .param("unitPrice", "1800000")
                        .param("discount", "5")
                        .param("description", "Mô tả đã cập nhật")
                        .param("categoryId", String.valueOf(catId))
                        .param("quantity", "12")
                        .param("status", "1")
                        .with(req -> {
                            req.setMethod("PUT");
                            return req;
                        }))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.body.productName").value("Test Product Updated"));

        mockMvc.perform(delete("/api/product/deleteProduct").param("productId", String.valueOf(id)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));
    }
}
