#!/bin/bash

curl --location --request POST "http://localhost:8080/realms/spring-kafka/protocol/openid-connect/token" \
--header "Content-Type: application/x-www-form-urlencoded" \
--data-urlencode "client_secret=GEBVdKJyqD4XiD26a4CPFjnjfO4QJOA8" \
--data-urlencode "client_id=orders" \
--data-urlencode "username=testuser" \
--data-urlencode "password=testpass" \
--data-urlencode "grant_type=password"
