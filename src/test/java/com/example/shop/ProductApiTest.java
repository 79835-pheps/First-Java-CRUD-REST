package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Tests the REST API using an in-memory test database. */
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:producttest")
@AutoConfigureMockMvc
class ProductApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void listsProducts() throws Exception {
        mvc.perform(get("/api/products")).andExpect(status().isOk());
    }

    @Test
    void filtersByName() throws Exception {
        mvc.perform(get("/api/products?name=laptop"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].name", everyItem(containsStringIgnoringCase("laptop"))));
    }

    @Test
    void createsProduct() throws Exception {
        mvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Keyboard\",\"category\":\"Electronics\",\"price\":149.99}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    void rejectsNegativePrice() throws Exception {
        mvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Bad\",\"category\":\"X\",\"price\":-5}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownProductGives404() throws Exception {
        mvc.perform(delete("/api/products/12345")).andExpect(status().isNotFound());
    }

    @Test
    void infoIsPublic() throws Exception {
        mvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").exists());
    }
}
