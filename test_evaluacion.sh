#!/bin/bash
javac src/EvaluacionCandidato.java
if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Test 2 -> descartado
echo "Testing input 2..."
echo "2" | java -cp src EvaluacionCandidato > output.txt
if grep -q "descartado" output.txt; then
  echo "Pass"
else
  echo "Fail"
  cat output.txt
  exit 1
fi

# Test 5 -> en suspenso
echo "Testing input 5..."
echo "5" | java -cp src EvaluacionCandidato > output.txt
if grep -q "en suspenso" output.txt; then
  echo "Pass"
else
  echo "Fail"
  cat output.txt
  exit 1
fi

# Test 6 -> aceptable
echo "Testing input 6..."
echo "6" | java -cp src EvaluacionCandidato > output.txt
if grep -q "aceptable" output.txt; then
  echo "Pass"
else
  echo "Fail"
  cat output.txt
  exit 1
fi

# Test 8 -> notable
echo "Testing input 8..."
echo "8" | java -cp src EvaluacionCandidato > output.txt
if grep -q "notable" output.txt; then
  echo "Pass"
else
  echo "Fail"
  cat output.txt
  exit 1
fi

# Test 10 -> sobresaliente
echo "Testing input 10..."
echo "10" | java -cp src EvaluacionCandidato > output.txt
if grep -q "sobresaliente" output.txt; then
  echo "Pass"
else
  echo "Fail"
  cat output.txt
  exit 1
fi

rm output.txt
echo "All tests passed!"
