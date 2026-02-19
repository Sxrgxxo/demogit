#!/bin/bash
# Compile the Java file
javac src/Jubilacion.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

echo "Running tests..."

# Test 1: Hombre, 65 (Should retire)
echo -e "hombre\n65" | java -cp src Jubilacion > output.txt
if grep -q "Puede jubilarse" output.txt; then
  echo "Test 1 Passed: Hombre 65 -> Puede jubilarse"
else
  echo "Test 1 Failed: Hombre 65"
  cat output.txt
fi

# Test 2: Hombre, 64 (Should not retire)
echo -e "hombre\n64" | java -cp src Jubilacion > output.txt
if grep -q "No puede jubilarse" output.txt; then
  echo "Test 2 Passed: Hombre 64 -> No puede jubilarse"
else
  echo "Test 2 Failed: Hombre 64"
  cat output.txt
fi

# Test 3: Mujer, 60 (Should retire)
echo -e "mujer\n60" | java -cp src Jubilacion > output.txt
if grep -q "Puede jubilarse" output.txt; then
  echo "Test 3 Passed: Mujer 60 -> Puede jubilarse"
else
  echo "Test 3 Failed: Mujer 60"
  cat output.txt
fi

# Test 4: Mujer, 59 (Should not retire)
echo -e "mujer\n59" | java -cp src Jubilacion > output.txt
if grep -q "No puede jubilarse" output.txt; then
  echo "Test 4 Passed: Mujer 59 -> No puede jubilarse"
else
  echo "Test 4 Failed: Mujer 59"
  cat output.txt
fi

rm output.txt
