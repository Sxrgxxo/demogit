#!/bin/bash
# Compile the Java file
javac src/TicketBCP.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Run the program with sample input
# Input:
# Name: Maria Gonzalez
# Account: 987654321
# Operation: 5555
# Day: 10
# Year: 2024
# Rate: 3.75
# Amount: 500.00
# Currency: S
# Copy: true
echo -e "Maria Gonzalez\n987654321\n5555\n10\n2024\n3.75\n500.00\nS\ntrue" | java -cp src TicketBCP > output.txt

# Verify the output
echo "Verifying output..."

# Expected strings to check
if grep -q "CLIENTE:         MARIA GONZALEZ" output.txt && \
   grep -q "CUENTA:          987654321" output.txt && \
   grep -q "NRO OPERACIÓN:   5555" output.txt && \
   grep -q "FECHA:           10/Mar/2024" output.txt && \
   grep -q "MONTO:           500.00 S" output.txt && \
   grep -q "TASA CAMBIO:     3.75" output.txt && \
   grep -q "COPIA VOUCHER:   SI" output.txt; then
  echo "Test passed!"
  cat output.txt
  rm output.txt
  exit 0
else
  echo "Test failed!"
  echo "Expected Output components not found."
  echo "Actual Output:"
  cat output.txt
  rm output.txt
  exit 1
fi
