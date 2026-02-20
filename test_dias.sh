#!/bin/bash
# Compile the Java file
javac src/DiasDelMes.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Run the program with sample input
# Input: Month=2, Year=2024
echo -e "2\n2024" | java -cp src DiasDelMes > output_leap.txt
# Input: Month=2, Year=2023
echo -e "2\n2023" | java -cp src DiasDelMes > output_non_leap.txt
# Input: Month=1, Year=2023
echo -e "1\n2023" | java -cp src DiasDelMes > output_jan.txt

# Verify the output
echo "Verifying output..."
fail=0

if grep -q "29 días" output_leap.txt; then
  echo "Leap year test passed!"
else
  echo "Leap year test failed!"
  fail=1
fi

if grep -q "28 días" output_non_leap.txt; then
  echo "Non-leap year test passed!"
else
  echo "Non-leap year test failed!"
  fail=1
fi

if grep -q "31 días" output_jan.txt; then
  echo "January test passed!"
else
  echo "January test failed!"
  fail=1
fi

if [ $fail -eq 0 ]; then
  echo "All tests passed!"
  rm output_leap.txt output_non_leap.txt output_jan.txt
  exit 0
else
  echo "Some tests failed!"
  rm output_leap.txt output_non_leap.txt output_jan.txt
  exit 1
fi
