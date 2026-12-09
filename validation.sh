#!/usr/bin/env bash
set -e

echo "===== RUNNING TESTS ====="
./run_tests.sh

echo "===== RUNNING STATIC ANALYSIS ====="
./run_static_analysis.sh

echo "===== RUNNING COVERAGE ====="
./run_coverage.sh

echo "===== ALL CHECKS PASSED ====="