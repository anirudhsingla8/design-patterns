#!/bin/bash

# Java Spring Boot Learning Application - API Test Script
# This script tests all the endpoints of the learning application

echo "========================================="
echo "Java Spring Boot Learning API Test"
echo "========================================="
echo ""

# Base URL
BASE_URL="http://localhost:8080/api/learning"

# Function to test endpoint
test_endpoint() {
    echo "Testing: $1"
    echo "Response:"
    curl -s "$BASE_URL$2" | python3 -m json.tool
    echo ""
    echo "-----------------------------------------"
    echo ""
}

# Test main endpoint
test_endpoint "Main Endpoint" "/"

# Test OOP Concepts
test_endpoint "OOP Concepts" "/oop"

# Test Design Patterns
test_endpoint "Singleton Pattern" "/patterns/singleton"
test_endpoint "Factory Pattern" "/patterns/factory"
test_endpoint "Strategy Pattern" "/patterns/strategy"
test_endpoint "Observer Pattern" "/patterns/observer"
test_endpoint "Builder Pattern" "/patterns/builder"
test_endpoint "Decorator Pattern" "/patterns/decorator"
test_endpoint "Adapter Pattern" "/patterns/adapter"
test_endpoint "Template Method Pattern" "/patterns/template"
test_endpoint "Command Pattern" "/patterns/command"
test_endpoint "Proxy Pattern" "/patterns/proxy"

echo "========================================="
echo "All tests completed!"
echo "========================================="
