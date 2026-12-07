package vn.iotstar.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Category & Product RESTful API")
                        .version("1.0.0")
                        .description("Bài tập Lập Trình Web — RESTful API CRUD Category & Product, Upload File, Swagger 3 (OpenAPI) và AJAX")
                        .contact(new Contact()
                                .name("Trương Gia Kiệt (JiaysTM17)")
                                .url("https://github.com/JiaysTM17")));
    }
}
