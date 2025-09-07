#!/bin/bash

# Saucedemo Test Runner Script
# This script automatically runs tests and generates comprehensive reports

echo "🚀 Saucedemo Test Suite Runner"
echo "================================"
echo ""

# Clean and compile
echo "📦 Cleaning and compiling project..."
mvn clean compile test-compile

if [ $? -ne 0 ]; then
    echo "❌ Compilation failed!"
    exit 1
fi

echo ""
echo "🧪 Running test suite with automatic reporting..."
echo ""

# Run tests - the Maven plugin will automatically generate reports
mvn test

# Capture exit code
TEST_EXIT_CODE=$?

echo ""
echo "📊 Test execution completed with exit code: $TEST_EXIT_CODE"

# Check if reports were generated
if [ -d "src/test/resources/test-results" ]; then
    echo "📄 Test reports generated in: src/test/resources/test-results/"
    echo "📋 Available reports:"
    ls -la src/test/resources/test-results/
else
    echo "⚠️  No test reports found in expected location"
fi

if [ $TEST_EXIT_CODE -eq 0 ]; then
    echo ""
    echo "✅ All tests passed successfully!"
    echo "🎯 Test suite completed successfully!"
else
    echo ""
    echo "❌ Some tests failed. Check the detailed reports for more information."
fi

echo ""
echo "🏁 Test execution completed at: $(date)"
