#!/bin/bash

# Compile the Java file
javac src/SumaImpares.java

if [ $? -eq 0 ]; then
    echo "Compilation successful."

    # Run the Java program
    java -cp src SumaImpares
else
    echo "Compilation failed."
    exit 1
fi
