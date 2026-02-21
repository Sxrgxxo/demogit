#!/bin/bash
javac src/NumerosRomanos.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

run_test() {
  input=$1
  expected=$2
  description=$3

  echo -e "$input" | java -cp src NumerosRomanos > output.txt

  if grep -q "$expected" output.txt; then
    echo "PASS: $description"
  else
    echo "FAIL: $description"
    echo "Expected: $expected"
    echo "Got:"
    cat output.txt
  fi
}

run_test "1\nM" "El número romano es: I" "1 -> I (Upper)"
run_test "4\nm" "El número romano es: iv" "4 -> iv (Lower)"
run_test "9\nM" "El número romano es: IX" "9 -> IX (Upper)"
run_test "40\nm" "El número romano es: xl" "40 -> xl (Lower)"
run_test "49\nM" "El número romano es: XLIX" "49 -> XLIX (Upper)"
run_test "50\nm" "El número romano es: l" "50 -> l (Lower)"
run_test "51\nM" "Error: El número debe estar entre 1 y 50." "51 -> Error"

rm output.txt
