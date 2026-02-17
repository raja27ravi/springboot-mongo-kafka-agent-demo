#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"

echo "1) Health..."
curl -fsS "$BASE_URL/actuator/health" | head -c 200
echo

echo "2) Create order..."
CREATE_RESP=$(curl -fsS -X POST "$BASE_URL/api/orders"   -H "Content-Type: application/json"   -d '{"customerId":"C-100","items":[{"sku":"SKU-1","qty":2}]}' )

echo "$CREATE_RESP" | head -c 300
echo

ORDER_ID=$(echo "$CREATE_RESP" | python3 -c "import sys, json; print(json.load(sys.stdin)['id'])")
echo "Order ID: $ORDER_ID"

echo "3) Get order..."
curl -fsS "$BASE_URL/api/orders/$ORDER_ID" | head -c 300
echo

echo "4) Update order..."
curl -fsS -X PUT "$BASE_URL/api/orders/$ORDER_ID"   -H "Content-Type: application/json"   -d '{"status":"CONFIRMED"}' | head -c 300
echo

echo "5) List orders..."
curl -fsS "$BASE_URL/api/orders" | head -c 300
echo

echo "OK ✅"
