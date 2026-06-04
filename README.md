# Ecommerce MCP Server

## Overview

A simple Ecommerce MCP (Model Context Protocol) server built using Java, Spring Boot, H2 Database, and Spring Data JPA.

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database

## Implemented MCP Tools

### search_products

Search products by keyword.

### get_product_details

Get complete product information using product ID.

### check_inventory

Check inventory using SKU.

## MCP Endpoint

POST http://localhost:8080/mcp

## Sample Request

{
"jsonrpc":"2.0",
"id":"2",
"method":"tools/call",
"params":{
"name":"search_products",
"query":"laptop"
}
}

## Run Application

mvn spring-boot:run
