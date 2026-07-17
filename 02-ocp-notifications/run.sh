#!/bin/bash
echo "Compilando módulo OCP..."
mvn clean compile
echo "Ejecutando módulo OCP..."
mvn exec:java -Dexec.mainClass="ocp.Main"
