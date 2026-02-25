#!/bin/bash
javac src/ReporteCalificaciones.java
if [ $? -ne 0 ]; then
    echo "Compilation failed"
    exit 1
fi

output=$(java -cp src ReporteCalificaciones)
echo "$output"

if echo "$output" | grep -q "Juan Perez" && \
   echo "$output" | grep -q "REPORTE DE CALIFICACIONES" && \
   echo "$output" | grep -q "PROMEDIO TOTAL DEL GRUPO"; then
    echo "Test Passed: Output contains expected strings."
else
    echo "Test Failed: Output missing expected strings."
    exit 1
fi
