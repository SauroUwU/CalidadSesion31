#!/bin/bash
echo "Compilando módulo ISP..."
mvn clean compile
echo "Ejecutando módulo ISP..."
mvn exec:java -Dexec.mainClass="isp.Main"
