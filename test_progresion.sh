#!/bin/bash

# Compile
javac src/ProgresionAritmetica.java
if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

# Test case 1: Arithmetic Progression (2, 4, 6)
echo "Running Test Case 1: 2, 4, 6 (Expected: Yes)"
echo -e "2\n4\n6" | java -cp src ProgresionAritmetica > output_test1.txt
cat output_test1.txt

if grep -q "Los números están en progresión aritmética." output_test1.txt; then
    echo "Test Case 1 Passed!"
else
    echo "Test Case 1 Failed!"
    exit 1
fi

# Test case 2: Not Arithmetic Progression (2, 4, 7)
echo "Running Test Case 2: 2, 4, 7 (Expected: No)"
echo -e "2\n4\n7" | java -cp src ProgresionAritmetica > output_test2.txt
cat output_test2.txt

if grep -q "Los números NO están en progresión aritmética." output_test2.txt; then
    echo "Test Case 2 Passed!"
else
    echo "Test Case 2 Failed!"
    exit 1
fi

rm output_test1.txt output_test2.txt
echo "All tests passed!"
