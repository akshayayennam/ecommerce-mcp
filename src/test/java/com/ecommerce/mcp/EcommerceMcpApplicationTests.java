package com.ecommerce.mcp;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class EcommerceMcpApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void testInitialize() throws Exception {

        String request = """
        {
          "jsonrpc":"2.0",
          "id":"1",
          "method":"initialize"
        }
        """;

        mockMvc.perform(
                post("/mcp")
                .header("Authorization",
                        "Bearer mcp-secret-token")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isOk());
    }

    @Test
    void testToolsList() throws Exception {

        String request = """
        {
          "jsonrpc":"2.0",
          "id":"2",
          "method":"tools/list"
        }
        """;

        mockMvc.perform(
                post("/mcp")
                .header("Authorization",
                        "Bearer mcp-secret-token")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchProducts() throws Exception {

        String request = """
        {
          "jsonrpc":"2.0",
          "id":"3",
          "method":"tools/call",
          "params":{
            "name":"search_products",
            "query":"laptop"
          }
        }
        """;

        mockMvc.perform(
                post("/mcp")
                .header("Authorization",
                        "Bearer mcp-secret-token")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isOk());
    }
}