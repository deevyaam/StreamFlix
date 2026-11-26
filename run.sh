#!/usr/bin/env sh
# Compile and start StreamFlix. Pass "console" to use the text menu.
cd "$(dirname "$0")" || exit 1
mkdir -p build/classes
javac -d build/classes src/*.java || { echo "Compilation failed."; exit 1; }
java -cp build/classes StreamFlix "$@"
