package com.example.product;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
@WebMvcTest(ProductController.class)
class ProductControllerTest {
  @Autowired MockMvc mvc;
  @MockBean ProductRepository repo;
  @Test void listOk() throws Exception {
    mvc.perform(get("/api/products").header("Authorization", "Bearer secret123")).andExpect(status().isOk());
  }
  @Test void noKey() throws Exception { mvc.perform(get("/api/products")).andExpect(status().isUnauthorized()); }
}
