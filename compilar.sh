#!/bin/bash

set -e

ROOT="$(cd "$(dirname "$0")" && pwd)"

echo "===================================="
echo "   COMPILACION DE SALUDUY"
echo "===================================="

echo "[1/3] Compilando Servidor Central..."
mvn -f "$ROOT/pom.xml" clean package

echo "[2/3] Compilando aplicacion movil..."
mvn -f "$ROOT/servidorMovil/pom.xml" clean package

echo "[3/3] Compilando aplicacion web..."
mvn -f "$ROOT/servidorWeb/pom.xml" clean package

echo "===================================="
echo "   COMPILACION FINALIZADA"
echo "===================================="
