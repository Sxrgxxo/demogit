#!/bin/bash

# Compile the Java file
javac src/CambioProducto.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

echo "Running tests..."

# Function to run a test case
run_test() {
  local price=$1
  local day=$2
  local expected=$3
  local description=$4

  echo "Test: $description (Price=$price, Day=$day)"

  # Construct input string. Note the newlines.
  # First input: price, Second input: day
  input="$price
$day"

  # Run the Java program
  echo "$input" | java -cp src CambioProducto > output.txt

  # Check if the output contains the expected string
  if grep -q "$expected" output.txt; then
    echo "PASS"
  else
    echo "FAIL"
    echo "Expected: $expected"
    echo "Actual output:"
    cat output.txt
    rm output.txt
    exit 1
  fi
  rm output.txt
}

# Test Case 1: Price 60, Day 1 (Procede) - 50<=60<=80, Day 1
run_test "60" "1" "Procede" "Valid Case 1 (50<=P<=80, D=1)"

# Test Case 2: Price 130, Day 2 (Procede) - 130>=120, Day!=3,4
run_test "130" "2" "Procede" "Valid Case 2 (P>=120, D!=3,4)"

# Test Case 3: Price 40, Day 1 (No Procede) - Price < 50
run_test "40" "1" "No Procede" "Invalid Price Case 1 (P<50)"

# Test Case 4: Price 60, Day 2 (No Procede) - Day != 1
run_test "60" "2" "No Procede" "Invalid Day Case 1 (D!=1)"

# Test Case 5: Price 130, Day 3 (No Procede) - Day == 3
run_test "130" "3" "No Procede" "Invalid Day Case 2 (D=3)"

# Test Case 6: Price 130, Day 4 (No Procede) - Day == 4
run_test "130" "4" "No Procede" "Invalid Day Case 2 (D=4)"

echo "All tests passed!"
exit 0
