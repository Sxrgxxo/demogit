#!/bin/bash

# Compile the Java file
javac src/Nota.java
if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

echo "Running tests..."

# Test 12: Should show "Aprobado" but NOT "¡Muy bien hecho!"
output=$(echo "12" | java -cp src Nota)
if echo "$output" | grep -q "Aprobado" && ! echo "$output" | grep -q "¡Muy bien hecho!"; then
  echo "Test 12 passed"
else
  echo "Test 12 failed. Output:"
  echo "$output"
  exit 1
fi

# Test 16: Should show "Aprobado" and "¡Muy bien hecho!" but NOT "Felicitaciones"
output=$(echo "16" | java -cp src Nota)
if echo "$output" | grep -q "Aprobado" && echo "$output" | grep -q "¡Muy bien hecho!" && ! echo "$output" | grep -q "Felicitaciones"; then
  echo "Test 16 passed"
else
  echo "Test 16 failed. Output:"
  echo "$output"
  exit 1
fi

# Test 18: Should show all three messages
output=$(echo "18" | java -cp src Nota)
if echo "$output" | grep -q "Aprobado" && echo "$output" | grep -q "¡Muy bien hecho!" && echo "$output" | grep -q "Felicitaciones"; then
  echo "Test 18 passed"
else
  echo "Test 18 failed. Output:"
  echo "$output"
  exit 1
fi

# Test 10: Should show none of the above
output=$(echo "10" | java -cp src Nota)
if ! echo "$output" | grep -E "Aprobado|¡Muy bien hecho!|Felicitaciones"; then
  echo "Test 10 passed"
else
  echo "Test 10 failed. Output:"
  echo "$output"
  exit 1
fi

echo "All tests passed successfully!"
