#!/bin/bash
# Compile the Java file
javac src/ProgresionAritmetica.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Test case 1: Arithmetic progression (2, 4, 6)
echo "Running test case 1: Arithmetic progression (2, 4, 6)"
echo -e "2\n4\n6" | java -cp src ProgresionAritmetica > output1.txt

if grep -q "Están en progresión aritmética." output1.txt; then
  echo "Test case 1 passed!"
else
  echo "Test case 1 failed!"
  cat output1.txt
  rm output1.txt
  exit 1
fi

rm output1.txt

# Test case 2: Not in arithmetic progression (2, 4, 7)
echo "Running test case 2: Not in arithmetic progression (2, 4, 7)"
echo -e "2\n4\n7" | java -cp src ProgresionAritmetica > output2.txt

if grep -q "No están en progresión aritmética." output2.txt; then
  echo "Test case 2 passed!"
else
  echo "Test case 2 failed!"
  cat output2.txt
  rm output2.txt
  exit 1
fi

rm output2.txt

echo "All tests passed!"
exit 0
