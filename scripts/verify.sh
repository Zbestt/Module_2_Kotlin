#!/usr/bin/env bash
set -uo pipefail
code=0
mkdir -p verification/device
git rev-parse HEAD > verification/device/commit.txt || exit 1
python3 scripts/capture.py || code=1
./gradlew :app:connectedDebugAndroidTest || code=1
exit "$code"
