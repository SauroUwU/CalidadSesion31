#!/bin/bash
echo "Compilando módulo DIP..."
mvn clean compile
echo "Ejecutando módulo DIP..."
mvn exec:java -Dexec.mainClass="dip.Main"
