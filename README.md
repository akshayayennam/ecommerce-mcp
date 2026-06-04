# Ecommerce MCP Server

## Overview

Ecommerce MCP (Model Context Protocol) Server built using Java 17, Spring Boot, Spring Data JPA, H2 Database, and PostgreSQL support.

The server exposes ecommerce tools through MCP JSON-RPC APIs and can be tested using Postman or any MCP-compatible client.

---

## Features

### MCP Methods

* initialize
* tools/list
* tools/call
* resources/list

### Ecommerce Tools

#### search_products

Search products by keyword.

Input:

```json
{
  "query": "laptop"
}
```

#### get_product_details

Get complete product information using product ID.

Input:

```json
{
  "product_id": "P1001"
}
```

#### check_inventory

Check inventory using SKU.

Input:

```json
{
  "sku": "SKU1001"
}
```

#### create_cart

Create a new cart.

Input:

```json
{
  "user_id": "user123"
}
```

#### add_to_cart

Add product to cart.

Input:

```json
{
  "cart_id": "generated-cart-id",
  "product_id": "P1001",
  "qty": 2
}
```

---

## Security

All MCP requests require Bearer Token authentication.

Header:

```http
Authorization: Bearer mcp-secret-token
```

Unauthorized requests return MCP-compliant error responses.

---

## Database

### Local Development

* H2 In-Memory Database

### Production

* PostgreSQL Supported

Profile:

```bash
application-postgres.properties
```

---

## Health Check

Actuator endpoint:

```http
GET http://localhost:8080/actuator/health
```

Example Response:

```json
{
  "status": "UP"
}
```

---

## MCP Endpoint

```http
POST http://localhost:8080/mcp
```

---

## Sample Initialize Request

```json
{
  "jsonrpc": "2.0",
  "id": "1",
  "method": "initialize"
}
```

---

## Sample Search Products Request

```json
{
  "jsonrpc": "2.0",
  "id": "2",
  "method": "tools/call",
  "params": {
    "name": "search_products",
    "query": "laptop"
  }
}
```

---

## Resources

```json
{
  "jsonrpc": "2.0",
  "id": "5",
  "method": "resources/list"
}
```

Returns product catalog resource metadata.

---

## Docker

Build:

```bash
docker build -t ecommerce-mcp .
```

Run:

```bash
docker-compose up
```

---

## Running Locally

```bash
mvn spring-boot:run
```

---

## Testing

Run JUnit Tests:

```bash
mvn test
```

Implemented using:

* JUnit 5
* Spring Boot Test
* MockMvc

---

## Seed Data

Application automatically loads 20 sample products during startup.

---

## Repository

GitHub Repository:

https://github.com/akshayayennam/ecommerce-mcp
