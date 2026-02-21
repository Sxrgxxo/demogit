#!/bin/bash
# Compile
javac src/RomanNumerals.java
if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Running tests..."

# Test 1: 49, Mayusculas
OUTPUT=$(echo -e "49\nMayusculas" | java -cp src RomanNumerals)
if echo "$OUTPUT" | grep -q "XLIX"; then
    echo "Test 1 (49, Mayusculas) Passed"
else
    echo "Test 1 (49, Mayusculas) Failed"
    echo "Output was: $OUTPUT"
    exit 1
fi

# Test 2: 4, Minusculas
OUTPUT=$(echo -e "4\nMinusculas" | java -cp src RomanNumerals)
if echo "$OUTPUT" | grep -q "iv"; then
    echo "Test 2 (4, Minusculas) Passed"
else
    echo "Test 2 (4, Minusculas) Failed"
    echo "Output was: $OUTPUT"
    exit 1
fi

# Test 3: 50, m
OUTPUT=$(echo -e "50\nm" | java -cp src RomanNumerals)
if echo "$OUTPUT" | grep -q "l"; then
    echo "Test 3 (50, m) Passed"
else
    echo "Test 3 (50, m) Failed"
    echo "Output was: $OUTPUT"
    exit 1
fi

# Test 4: 1, M
OUTPUT=$(echo -e "1\nM" | java -cp src RomanNumerals)
if echo "$OUTPUT" | grep -q "I"; then
    echo "Test 4 (1, M) Passed"
else
    echo "Test 4 (1, M) Failed"
    echo "Output was: $OUTPUT"
    exit 1
fi

echo "All tests passed!"
rm src/RomanNumerals.class
