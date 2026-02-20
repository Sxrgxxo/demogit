#!/bin/bash
# Compile the Java file
javac src/CalculadoraTiempo.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

run_test() {
  input="$1"
  expected_output="$2"
  test_name="$3"

  echo "Running test: $test_name"
  output=$(echo -e "$input" | java -cp src CalculadoraTiempo)

  if echo "$output" | grep -Fq "$expected_output"; then
    echo "PASS"
  else
    echo "FAIL"
    echo "Input: $input"
    echo "Expected: $expected_output"
    echo "Actual: $output"
    exit 1
  fi
}

# Test Case 1: Normal increment
# 10:10:10 -> 10:10:11
run_test "10\n10\n10" "10:10:11" "Normal increment"

# Test Case 2: Minute rollover
# 10:10:59 -> 10:11:00
run_test "10\n10\n59" "10:11:00" "Minute rollover"

# Test Case 3: Hour rollover
# 10:59:59 -> 11:00:00
run_test "10\n59\n59" "11:00:00" "Hour rollover"

# Test Case 4: Day rollover
# 23:59:59 -> 00:00:00
run_test "23\n59\n59" "00:00:00" "Day rollover"

# Test Case 5: Invalid Hour
run_test "24\n0\n0" "Error: La hora debe estar entre 0 y 23." "Invalid Hour"

# Test Case 6: Invalid Minute
run_test "10\n60\n0" "Error: Los minutos deben estar entre 0 y 59." "Invalid Minute"

# Test Case 7: Invalid Second
run_test "10\n10\n60" "Error: Los segundos deben estar entre 0 y 59." "Invalid Second"

echo "All tests passed!"
exit 0
