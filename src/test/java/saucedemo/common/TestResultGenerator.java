package saucedemo.common;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Automatic test result generator that creates comprehensive reports
 */
public class TestResultGenerator {
    
    private static final String RESULTS_DIR = "src/test/resources/test-results";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public static void main(String[] args) {
        generateReport();
    }
    
    public static void generateReport() {
        try {
            // Create results directory
            File resultsDir = new File(RESULTS_DIR);
            if (!resultsDir.exists()) {
                resultsDir.mkdirs();
            }
            
            // Generate timestamp for filename
            String timestamp = LocalDateTime.now().format(DATE_FORMATTER);
            String reportFile = RESULTS_DIR + "/test-report_" + timestamp + ".txt";
            
            // Parse surefire reports
            List<TestClassResult> results = parseSurefireReports();
            
            // Write comprehensive report
            try (FileWriter writer = new FileWriter(reportFile)) {
                writeReportHeader(writer, timestamp);
                writeTestSummary(writer, results);
                writeDetailedResults(writer, results);
                writeReportFooter(writer);
            }
            
            // Print to console
            printToConsole(results);
            
            System.out.println("\n📊 Test Report Generated: " + reportFile);
            
        } catch (IOException e) {
            System.err.println("Error generating test report: " + e.getMessage());
        }
    }
    
    private static List<TestClassResult> parseSurefireReports() {
        List<TestClassResult> results = new ArrayList<>();
        
        File surefireDir = new File("target/surefire-reports");
        if (surefireDir.exists()) {
            File[] reportFiles = surefireDir.listFiles((dir, name) -> name.endsWith(".txt"));
            if (reportFiles != null) {
                for (File reportFile : reportFiles) {
                    TestClassResult result = parseReportFile(reportFile);
                    if (result != null) {
                        results.add(result);
                    }
                }
            }
        }
        
        return results;
    }
    
    private static TestClassResult parseReportFile(File reportFile) {
        try {
            String content = new String(java.nio.file.Files.readAllBytes(reportFile.toPath()));
            String[] lines = content.split("\n");
            
            String className = reportFile.getName().replace(".txt", "");
            int testsRun = 0;
            int failures = 0;
            int errors = 0;
            int skipped = 0;
            double timeElapsed = 0.0;
            
            for (String line : lines) {
                if (line.contains("Tests run:")) {
                    // Parse line like: "Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 5.479 s -- in saucedemo.cart.CartTest"
                    String[] parts = line.split(",");
                    for (String part : parts) {
                        part = part.trim();
                        if (part.startsWith("Tests run:")) {
                            testsRun = Integer.parseInt(part.split(":")[1].trim());
                        } else if (part.startsWith("Failures:")) {
                            failures = Integer.parseInt(part.split(":")[1].trim());
                        } else if (part.startsWith("Errors:")) {
                            errors = Integer.parseInt(part.split(":")[1].trim());
                        } else if (part.startsWith("Skipped:")) {
                            skipped = Integer.parseInt(part.split(":")[1].trim());
                        } else if (part.startsWith("Time elapsed:")) {
                            // Extract time from "Time elapsed: 5.479 s -- in saucedemo.cart.CartTest"
                            String timePart = part.split("--")[0].trim();
                            String timeStr = timePart.split(":")[1].trim().replace("s", "").trim();
                            timeElapsed = Double.parseDouble(timeStr);
                        }
                    }
                }
            }
            
            return new TestClassResult(className, testsRun, failures, errors, skipped, timeElapsed);
            
        } catch (Exception e) {
            System.err.println("Error parsing report file " + reportFile.getName() + ": " + e.getMessage());
            return null;
        }
    }
    
    private static void writeReportHeader(FileWriter writer, String timestamp) throws IOException {
        writer.write("=".repeat(80) + "\n");
        writer.write("                    SAUCEDEMO TEST EXECUTION REPORT\n");
        writer.write("=".repeat(80) + "\n");
        writer.write("Execution Date: " + LocalDateTime.now().format(DISPLAY_FORMATTER) + "\n");
        writer.write("Report Generated: " + timestamp + "\n");
        writer.write("=".repeat(80) + "\n\n");
    }
    
    private static void writeTestSummary(FileWriter writer, List<TestClassResult> results) throws IOException {
        int totalTests = results.stream().mapToInt(r -> r.testsRun).sum();
        int totalFailures = results.stream().mapToInt(r -> r.failures).sum();
        int totalErrors = results.stream().mapToInt(r -> r.errors).sum();
        int totalSkipped = results.stream().mapToInt(r -> r.skipped).sum();
        int passedTests = totalTests - totalFailures - totalErrors;
        double totalTime = results.stream().mapToDouble(r -> r.timeElapsed).sum();
        
        writer.write("TEST SUMMARY\n");
        writer.write("-".repeat(40) + "\n");
        writer.write("Total Tests: " + totalTests + "\n");
        writer.write("Passed: " + passedTests + " ✅\n");
        writer.write("Failed: " + totalFailures + " ❌\n");
        writer.write("Errors: " + totalErrors + " ⚠️\n");
        writer.write("Skipped: " + totalSkipped + " ⏭️\n");
        writer.write("Success Rate: " + String.format("%.1f", (double) passedTests / totalTests * 100) + "%\n");
        writer.write("Total Duration: " + String.format("%.2f", totalTime) + "s\n");
        writer.write("Average Duration: " + String.format("%.2f", totalTime / Math.max(results.size(), 1)) + "s per class\n\n");
    }
    
    private static void writeDetailedResults(FileWriter writer, List<TestClassResult> results) throws IOException {
        writer.write("DETAILED TEST RESULTS\n");
        writer.write("-".repeat(40) + "\n");
        
        for (TestClassResult result : results) {
            String status = (result.failures == 0 && result.errors == 0) ? "PASS ✅" : "FAIL ❌";
            writer.write(String.format("%-30s | %s | %d tests | %.2fs\n", 
                result.className, 
                status,
                result.testsRun,
                result.timeElapsed
            ));
        }
        writer.write("\n");
    }
    
    private static void writeReportFooter(FileWriter writer) throws IOException {
        writer.write("=".repeat(80) + "\n");
        writer.write("End of Report\n");
        writer.write("=".repeat(80) + "\n");
    }
    
    private static void printToConsole(List<TestClassResult> results) {
        int totalTests = results.stream().mapToInt(r -> r.testsRun).sum();
        int totalFailures = results.stream().mapToInt(r -> r.failures).sum();
        int totalErrors = results.stream().mapToInt(r -> r.errors).sum();
        int passedTests = totalTests - totalFailures - totalErrors;
        double totalTime = results.stream().mapToDouble(r -> r.timeElapsed).sum();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    TEST EXECUTION RESULTS");
        System.out.println("=".repeat(60));
        System.out.println("📊 SUMMARY:");
        System.out.println("   Total Tests: " + totalTests);
        System.out.println("   Passed: " + passedTests + " ✅");
        System.out.println("   Failed: " + totalFailures + " ❌");
        System.out.println("   Errors: " + totalErrors + " ⚠️");
        System.out.println("   Success Rate: " + String.format("%.1f", (double) passedTests / totalTests * 100) + "%");
        System.out.println("   Total Duration: " + String.format("%.2f", totalTime) + "s");
        
        System.out.println("\n📋 DETAILED RESULTS:");
        for (TestClassResult result : results) {
            String status = (result.failures == 0 && result.errors == 0) ? "PASS ✅" : "FAIL ❌";
            System.out.println(String.format("   %-25s | %s | %d tests | %.2fs", 
                result.className, 
                status,
                result.testsRun,
                result.timeElapsed
            ));
        }
        System.out.println("=".repeat(60));
    }
    
    private static class TestClassResult {
        final String className;
        final int testsRun;
        final int failures;
        final int errors;
        final int skipped;
        final double timeElapsed;
        
        TestClassResult(String className, int testsRun, int failures, int errors, int skipped, double timeElapsed) {
            this.className = className;
            this.testsRun = testsRun;
            this.failures = failures;
            this.errors = errors;
            this.skipped = skipped;
            this.timeElapsed = timeElapsed;
        }
    }
}
