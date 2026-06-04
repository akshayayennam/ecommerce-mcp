package com.ecommerce.mcp.mcp;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.mcp.service.ProductService;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;


@RestController
public class McpController {

    private final ProductService productService;

    public McpController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping(
            value = "/mcp/sse",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamEvents() {

        SseEmitter emitter =
                new SseEmitter(Long.MAX_VALUE);

        new Thread(() -> {

            try {

                emitter.send(
                        SseEmitter.event()
                                .name("connected")
                                .data("MCP SSE Connected"));

            } catch (IOException e) {

                emitter.completeWithError(e);
            }

        }).start();

        return emitter;
    }

    @PostMapping("/mcp")
    public McpResponse handleMcp(
            @RequestBody Map<String, Object> request) {

        McpResponse response = new McpResponse();

        response.setJsonrpc("2.0");
        response.setId(String.valueOf(request.get("id")));

        String method = String.valueOf(request.get("method"));

        // KEEP ALL YOUR EXISTING CODE BELOW THIS

        if ("initialize".equals(method)) {

            Map<String, Object> result = new HashMap<>();

            result.put("serverName", "ecommerce-mcp");
            result.put("version", "1.0");

            response.setResult(result);
        }

        else if ("tools/list".equals(method)) {

            Map<String, Object> result = new HashMap<>();

            // search_products
            Map<String, Object> searchTool = new HashMap<>();
            searchTool.put("name", "search_products");
            searchTool.put("description", "Search products by keyword");

            Map<String, Object> searchSchema = new HashMap<>();
            searchSchema.put("type", "object");

            Map<String, Object> searchProps = new HashMap<>();

            Map<String, Object> queryField = new HashMap<>();
            queryField.put("type", "string");

            Map<String, Object> limitField = new HashMap<>();
            limitField.put("type", "integer");

            searchProps.put("query", queryField);
            searchProps.put("limit", limitField);

            searchSchema.put("properties", searchProps);

            searchTool.put("inputSchema", searchSchema);

            // get_product_details
            Map<String, Object> detailsTool = new HashMap<>();
            detailsTool.put("name", "get_product_details");
            detailsTool.put("description", "Get product details by product id");

            Map<String, Object> detailsSchema = new HashMap<>();
            detailsSchema.put("type", "object");

            Map<String, Object> detailsProps = new HashMap<>();

            Map<String, Object> productIdField = new HashMap<>();
            productIdField.put("type", "string");

            detailsProps.put("product_id", productIdField);

            detailsSchema.put("properties", detailsProps);

            detailsTool.put("inputSchema", detailsSchema);

            // check_inventory
            Map<String, Object> inventoryTool = new HashMap<>();
            inventoryTool.put("name", "check_inventory");
            inventoryTool.put("description", "Check inventory by SKU");

            Map<String, Object> inventorySchema = new HashMap<>();
            inventorySchema.put("type", "object");

            Map<String, Object> inventoryProps = new HashMap<>();

            Map<String, Object> skuField = new HashMap<>();
            skuField.put("type", "string");

            inventoryProps.put("sku", skuField);

            inventorySchema.put("properties", inventoryProps);

            inventoryTool.put("inputSchema", inventorySchema);

            // create_cart
            Map<String, Object> cartTool = new HashMap<>();
            cartTool.put("name", "create_cart");
            cartTool.put("description", "Create a new cart");

            Map<String, Object> cartSchema = new HashMap<>();
            cartSchema.put("type", "object");

            Map<String, Object> cartProps = new HashMap<>();

            Map<String, Object> userField = new HashMap<>();
            userField.put("type", "string");

            cartProps.put("user_id", userField);

            cartSchema.put("properties", cartProps);

            cartTool.put("inputSchema", cartSchema);

            // add_to_cart
            Map<String, Object> addToCartTool = new HashMap<>();
            addToCartTool.put("name", "add_to_cart");
            addToCartTool.put("description", "Add product to cart");

            Map<String, Object> addSchema = new HashMap<>();
            addSchema.put("type", "object");

            Map<String, Object> addProps = new HashMap<>();

            Map<String, Object> cartIdField = new HashMap<>();
            cartIdField.put("type", "string");

            Map<String, Object> addProductField = new HashMap<>();
            addProductField.put("type", "string");

            Map<String, Object> qtyField = new HashMap<>();
            qtyField.put("type", "integer");

            addProps.put("cart_id", cartIdField);
            addProps.put("product_id", addProductField);
            addProps.put("qty", qtyField);

            addSchema.put("properties", addProps);

            addToCartTool.put("inputSchema", addSchema);

            result.put("tools", List.of(
                    searchTool,
                    detailsTool,
                    inventoryTool,
                    cartTool,
                    addToCartTool));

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

            else if ("create_cart".equals(toolName)) {

                String userId =
                        String.valueOf(params.get("user_id"));

                response.setResult(
                        productService.createCart(userId));
            }

            else if ("add_to_cart".equals(toolName)) {

                String cartId =
                        String.valueOf(params.get("cart_id"));

                String productId =
                        String.valueOf(params.get("product_id"));

                Integer qty =
                        Integer.valueOf(
                                String.valueOf(params.get("qty")));

                response.setResult(
                        productService.addToCart(
                                cartId,
                                productId,
                                qty));
            }
        }
        
        

        return response;
    }
}