#!/bin/bash

# Compile the program
javac src/ReporteEdades.java

# Check if compilation succeeded
if [ $? -ne 0 ]; then
  echo "Compilation failed."
  exit 1
fi

# Run the program with test input
printf "Carlos\n25\nAna\n22\nBeatriz\n30\nDaniel\n20\nElena\n28\n" | java -cp src ReporteEdades > output.txt

# Expected output
cat << EOF > expected_output.txt
Ingrese el nombre de la persona 1:
Ingrese la edad de Carlos:
Ingrese el nombre de la persona 2:
Ingrese la edad de Ana:
Ingrese el nombre de la persona 3:
Ingrese la edad de Beatriz:
Ingrese el nombre de la persona 4:
Ingrese la edad de Daniel:
Ingrese el nombre de la persona 5:
Ingrese la edad de Elena:

+----------------------+------+
| Nombre               | Edad |
+----------------------+------+
| Daniel               | 20   |
| Ana                  | 22   |
| Carlos               | 25   |
| Elena                | 28   |
| Beatriz              | 30   |
+----------------------+------+
EOF

# Compare output
diff -w output.txt expected_output.txt

if [ $? -eq 0 ]; then
  echo "Test passed."
  rm output.txt expected_output.txt
  exit 0
else
  echo "Test failed. Output:"
  cat output.txt
  rm output.txt expected_output.txt
  exit 1
fi
