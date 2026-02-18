#!/bin/bash
# Compile the Java file
javac src/BoletaPago.java

if [ $? -ne 0 ]; then
  echo "Compilation failed!"
  exit 1
fi

# Run the program with sample input
# Order: Nombre, Edad, Anio, ID, Telefono, Tarifa, Horas, Seguro, Genero
# Input: Juan Perez, 30, 2020, 101, 9876543210, 20.5, 40, true, M
echo -e "Juan Perez\n30\n2020\n101\n9876543210\n20.5\n40\ntrue\nM" | java -cp src BoletaPago > output.txt

# Verify the output
echo "Verifying output..."
cat output.txt

# Check for specific strings
FAILED=0

if ! grep -q "Nombre: JUAN PEREZ" output.txt; then
  echo "FAIL: Expected 'Nombre: JUAN PEREZ'"
  FAILED=1
fi

if ! grep -q "ID: 101" output.txt; then
  echo "FAIL: Expected 'ID: 101'"
  FAILED=1
fi

if ! grep -qE "Subtotal: 820[.,]00" output.txt; then
  echo "FAIL: Expected 'Subtotal: 820.00' or '820,00'"
  FAILED=1
fi

if ! grep -qE "Total a Pagar: 697[.,]00" output.txt; then
  echo "FAIL: Expected 'Total a Pagar: 697.00' or '697,00'"
  FAILED=1
fi

if ! grep -q "Genero: m" output.txt; then
  echo "FAIL: Expected 'Genero: m'"
  FAILED=1
fi

if [ $FAILED -eq 0 ]; then
  echo "All tests passed!"
  rm output.txt
  exit 0
else
  echo "Some tests failed."
  rm output.txt
  exit 1
fi
