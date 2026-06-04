package com.ecommerce.mcp.mcp;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.mcp.service.ProductService;

@RestController
public class McpController {

    private final ProductService productService;

    public McpController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/mcp")
    public McpResponse handleMcp(@RequestBody Map<String, Object> request) {

        McpResponse response = new McpResponse();

        response.setJsonrpc("2.0");
        response.setId(String.valueOf(request.get("id")));

        String method = String.valueOf(request.get("method"));

        if ("tools/list".equals(method)) {

            Map<String, Object> result = new HashMap<>();

            result.put("tools", List.of(
                    "search_products",
                    "get_product_details",
                    "check_inventory"));

            response.setResult(result);
        }
        else if ("tools/call".equals(method)) {

            Map<String, Object> params =
                    (Map<String, Object>) request.get("params");

            String toolName =
                    String.valueOf(params.get("name"));

            if ("search_products".equals(toolName)) {

                String query =
                        String.valueOf(params.get("query"));

                response.setResult(
                        productService.searchProducts(query));
            }

            else if ("get_product_details".equals(toolName)) {

                String productId =
                        String.valueOf(params.get("product_id"));

                response.setResult(
                        productService.getProductDetails(productId));
            }

            else if ("check_inventory".equals(toolName)) {

                String sku =
                        String.valueOf(params.get("sku"));

                response.setResult(
                        productService.checkInventory(sku));
            }
        }



        return response;
    }
}