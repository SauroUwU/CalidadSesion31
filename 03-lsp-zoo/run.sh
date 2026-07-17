#!/bin/bash
echo "Compilando módulo LSP..."
mvn clean compile
echo "Ejecutando módulo LSP..."
mvn exec:java -Dexec.mainClass="lsp.Main"
