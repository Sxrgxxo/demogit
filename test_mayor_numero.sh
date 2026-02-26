#!/bin/bash
# Compile the Java file
javac src/MayorNumero.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Run the program with sample input
# Input: 10, 5, 20, 0
printf "10\n5\n20\n0\n" | java -cp src MayorNumero > output.txt

# Verify the output
echo "Verifying output..."
if grep -q "El número mayor ingresado es: 20" output.txt; then
  echo "Test passed!"
  cat output.txt
  rm output.txt
  exit 0
else
  echo "Test failed!"
  echo "Expected Output: El número mayor ingresado es: 20"
  echo "Actual Output:"
  cat output.txt
  rm output.txt
  exit 1
fi
