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

        if ("initialize".equals(method)) {

            Map<String, Object> result = new HashMap<>();

            result.put("serverName", "ecommerce-mcp");
            result.put("version", "1.0");

            response.setResult(result);
        }

        else if ("tools/list".equals(method)) {

            Map<String, Object> result = new HashMap<>();

            Map<String, Object> searchTool = new HashMap<>();
            searchTool.put("name", "search_products");
            searchTool.put("description", "Search products by keyword");

            Map<String, Object> detailsTool = new HashMap<>();
            detailsTool.put("name", "get_product_details");
            detailsTool.put("description", "Get product details by product id");

            Map<String, Object> inventoryTool = new HashMap<>();
            inventoryTool.put("name", "check_inventory");
            inventoryTool.put("description", "Check inventory by SKU");

            result.put("tools", List.of(
                    searchTool,
                    detailsTool,
                    inventoryTool));

            response.setResult(result);
        }

        else if ("resources/list".equals(method)) {

            Map<String, Object> result = new HashMap<>();

            Map<String, Object> resource = new HashMap<>();

            resource.put("name", "product-catalog");
            resource.put("uri", "catalog.csv");
            resource.put("description", "Static product catalog");

            result.put("resources", List.of(resource));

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