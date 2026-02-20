#!/bin/bash

# Compile the Java program
javac src/Evaluacion.java
if [ $? -ne 0 ]; then
    echo "Compilation failed."
    exit 1
fi

# Define test cases: input expected_output
declare -a tests=(
    "0;descartado"
    "2;descartado"
    "4;descartado"
    "5;en suspenso"
    "6;aceptable"
    "7;notable"
    "8;notable"
    "9;sobresaliente"
    "10;sobresaliente"
    "11;Puntuación inválida"
    "-1;Puntuación inválida"
)

# Run tests
all_passed=true

for test in "${tests[@]}"; do
    input="${test%%;*}"
    expected="${test#*;}"

    echo "Testing with input: $input"
    output=$(echo "$input" | java -cp src Evaluacion)

    if echo "$output" | grep -q "$expected"; then
        echo "PASS: Output contains '$expected'"
    else
        echo "FAIL: Expected '$expected', but got:"
        echo "$output"
        all_passed=false
    fi
    echo "-----------------------------------"
done

if $all_passed; then
    echo "All tests passed."
    exit 0
else
    echo "Some tests failed."
    exit 1
fi
