#!/bin/bash
# Compile the Java file
javac src/BoletaPago.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Run the program with sample input
# Input: Name=Juan Perez, Hours=40, Rate=10, Discount=10
echo -e "Juan Perez\n40\n10\n10" | java -cp src BoletaPago > output.txt

# Verify the output
echo "Verifying output..."
if grep -q "Subtotal: 400,00" output.txt && grep -q "Total a Pagar: 360,00" output.txt; then
  echo "Test passed!"
  cat output.txt
  rm output.txt
  exit 0
elif grep -q "Subtotal: 400.00" output.txt && grep -q "Total a Pagar: 360.00" output.txt; then
  echo "Test passed!"
  cat output.txt
  rm output.txt
  exit 0
else
  echo "Test failed!"
  echo "Expected Subtotal: 400.00 or 400,00"
  echo "Expected Total: 360.00 or 360,00"
  echo "Actual Output:"
  cat output.txt
  rm output.txt
  exit 1
fi
