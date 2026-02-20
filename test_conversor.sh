#!/bin/bash
# Compile the Java file
javac src/ConversorMonedas.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Run the program with sample input
# Input: Source=1 (Soles), Dest=2 (Dolares), Amount=100
echo -e "1\n2\n100" | java -cp src ConversorMonedas > output_1.txt

# Verify the output
echo "Verifying Soles -> Dolares..."
if grep -q "Monto convertido: 26,18" output_1.txt || grep -q "Monto convertido: 26.18" output_1.txt; then
  echo "Test 1 passed!"
else
  echo "Test 1 failed!"
  echo "Expected: 26.18"
  cat output_1.txt
  rm output_1.txt
  exit 1
fi
rm output_1.txt

# Input: Source=2 (Dolares), Dest=3 (Euros), Amount=100
# 100 USD -> 382 PEN -> 382 / 4.17 = 91.6067... -> 91.61
echo -e "2\n3\n100" | java -cp src ConversorMonedas > output_2.txt

echo "Verifying Dolares -> Euros..."
if grep -q "Monto convertido: 91,61" output_2.txt || grep -q "Monto convertido: 91.61" output_2.txt; then
  echo "Test 2 passed!"
else
  echo "Test 2 failed!"
  echo "Expected: 91.61"
  cat output_2.txt
  rm output_2.txt
  exit 1
fi
rm output_2.txt

exit 0
