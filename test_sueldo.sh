#!/bin/bash
# Compile the Java file
javac src/CalculadoraSueldo.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

echo "Running tests..."

# Test Case 1: 40 hours, rate 10 -> 400.00
echo -e "40\n10" | java -cp src CalculadoraSueldo > output_1.txt
if grep -q "Sueldo Semanal: 400[.,]00" output_1.txt; then
  echo "Test 1 Passed (40h -> 400.00)"
else
  echo "Test 1 Failed!"
  cat output_1.txt
  rm output_1.txt
  exit 1
fi
rm output_1.txt

# Test Case 2: 45 hours, rate 10 -> 500.00 (40*10 + 5*20)
echo -e "45\n10" | java -cp src CalculadoraSueldo > output_2.txt
if grep -q "Sueldo Semanal: 500[.,]00" output_2.txt; then
  echo "Test 2 Passed (45h -> 500.00)"
else
  echo "Test 2 Failed!"
  cat output_2.txt
  rm output_2.txt
  exit 1
fi
rm output_2.txt

# Test Case 3: 55 hours, rate 10 -> 750.00 (40*10 + 10*20 + 5*30)
echo -e "55\n10" | java -cp src CalculadoraSueldo > output_3.txt
if grep -q "Sueldo Semanal: 750[.,]00" output_3.txt; then
  echo "Test 3 Passed (55h -> 750.00)"
else
  echo "Test 3 Failed!"
  cat output_3.txt
  rm output_3.txt
  exit 1
fi
rm output_3.txt

echo "All tests passed!"
exit 0
