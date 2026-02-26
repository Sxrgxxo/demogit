#!/bin/bash
# Compile the Java file
javac src/BucleSuma.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Run the program
java -cp src BucleSuma > output.txt

# Verify the output
echo "Verifying output..."
if grep -q "El bucle se detuvo en el número: 17" output.txt && grep -q "Suma total: 108" output.txt; then
  echo "Test passed!"
  cat output.txt
  rm output.txt
  exit 0
else
  echo "Test failed!"
  echo "Expected stop at: 17"
  echo "Expected sum: 108"
  echo "Actual Output:"
  cat output.txt
  rm output.txt
  exit 1
fi
