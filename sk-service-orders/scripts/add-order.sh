#!/bin/bash

JSON=$(printf '{"orderId":"%s"}' "$1")

curl -X POST \
  -H "Content-Type: application/json" \
  -d $JSON \
  http://localhost:8180/order