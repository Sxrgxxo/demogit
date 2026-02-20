#!/bin/bash

# Compile the Java program
javac src/Evaluacion.java
if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

# Function to run a test case
run_test() {
    input="$1"
    expected="$2"

    output=$(echo "$input" | java -cp src Evaluacion)

    if echo "$output" | grep -q "$expected"; then
        echo "Test passed for input $input: Output contained '$expected'"
    else
        echo "Test failed for input $input: Expected '$expected', got '$output'"
        exit 1
    fi
}

# Run test cases
run_test "2" "descartado"
run_test "5" "en suspenso"
run_test "6" "aceptable"
run_test "7" "notable"
run_test "8" "notable"
run_test "9" "sobresaliente"
run_test "10" "sobresaliente"
run_test "11" "Puntuación inválida."
run_test "-1" "Puntuación inválida."

echo "All tests passed!"
