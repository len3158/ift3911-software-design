#!/usr/bin/env bash
# Build and launch the microwave statechart demo (Swing).
set -euo pipefail
cd "$(dirname "$0")/Devoir2/Microwave"
mkdir -p build
javac -d build $(find src -name '*.java')
java -cp build microwave.MicrowaveApp
