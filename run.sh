#!/usr/bin/env bash
# run.sh — 빌드, 테스트, 실행을 한 번에 수행하는 harness 스크립트

set -e

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"

echo "=== [1/3] 빌드 ==="
"$SCRIPT_DIR/gradlew" -p "$SCRIPT_DIR" classes

echo ""
echo "=== [2/3] 테스트 ==="
"$SCRIPT_DIR/gradlew" -p "$SCRIPT_DIR" test

echo ""
echo "=== [3/3] 실행 (Ctrl+C 로 종료) ==="
"$SCRIPT_DIR/gradlew" -p "$SCRIPT_DIR" run 2>/dev/null || \
  java -cp "$SCRIPT_DIR/build/classes/java/main" com.ssemi.App
