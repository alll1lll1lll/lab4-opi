#!/bin/bash
# Сборка проекта

set -e

echo "==> Сборка проекта..."
mvn clean package -DskipTests

echo ""
echo "[OK] WAR собран: target/web3.war"
