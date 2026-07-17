#!/bin/bash
echo "Compilando módulo SRP..."
mvn clean compile
echo "Ejecutando módulo SRP..."
mvn exec:java -Dexec.mainClass="srp.Main"