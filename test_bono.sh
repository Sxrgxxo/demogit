#!/bin/bash

# Compile the Java file
javac src/Bono.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

echo "Running tests..."

# Test 1: Age 65, Income 800 (Eligible)
echo -e "65\n800" | java -cp src Bono > output_1.txt
if grep -q "Le corresponde el bono" output_1.txt; then
  echo "Test 1 Passed (Eligible)"
else
  echo "Test 1 Failed"
  cat output_1.txt
  exit 1
fi

# Test 2: Age 65, Income 801 (Not Eligible)
echo -e "65\n801" | java -cp src Bono > output_2.txt
if grep -q "No le corresponde el bono" output_2.txt; then
  echo "Test 2 Passed (Income too high)"
else
  echo "Test 2 Failed"
  cat output_2.txt
  exit 1
fi

# Test 3: Age 64, Income 800 (Not Eligible)
echo -e "64\n800" | java -cp src Bono > output_3.txt
if grep -q "No le corresponde el bono" output_3.txt; then
  echo "Test 3 Passed (Too young)"
else
  echo "Test 3 Failed"
  cat output_3.txt
  exit 1
fi

# Test 4: Age 70, Income 500 (Eligible)
echo -e "70\n500" | java -cp src Bono > output_4.txt
if grep -q "Le corresponde el bono" output_4.txt; then
  echo "Test 4 Passed (Eligible)"
else
  echo "Test 4 Failed"
  cat output_4.txt
  exit 1
fi

echo "All tests passed!"
rm output_*.txt
exit 0
