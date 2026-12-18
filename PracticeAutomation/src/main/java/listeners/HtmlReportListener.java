package listeners;

import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.xml.XmlSuite;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HtmlReportListener implements IReporter {

    @Override
    public void generateReport(
            List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory) {

        if (outputDirectory == null || outputDirectory.isBlank()) {
            throw new IllegalArgumentException("TestNG output directory is missing");
        }

        List<ITestResult> passed = new ArrayList<>();
        List<ITestResult> failed = new ArrayList<>();
        List<ITestResult> skipped = new ArrayList<>();

        for (ISuite suite : suites) {
            for (ISuiteResult suiteResult : suite.getResults().values()) {
                ITestContext context = suiteResult.getTestContext();
                passed.addAll(context.getPassedTests().getAllResults());
                failed.addAll(context.getFailedTests().getAllResults());
                skipped.addAll(context.getSkippedTests().getAllResults());
            }
        }

        passed.sort(Comparator.comparingLong(ITestResult::getStartMillis));
        failed.sort(Comparator.comparingLong(ITestResult::getStartMillis));
        skipped.sort(Comparator.comparingLong(ITestResult::getStartMillis));

        Path reportPath = Path.of(outputDirectory).resolve("index.html");
        try {
            Files.createDirectories(reportPath.getParent());
            Files.writeString(
                    reportPath,
                    createReport(passed, failed, skipped),
                    StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not write TestNG HTML report to " + reportPath, e);
        }

        System.out.println("HTML report: " + reportPath.toAbsolutePath());
    }

    private String createReport(
            List<ITestResult> passed,
            List<ITestResult> failed,
            List<ITestResult> skipped) {

        StringBuilder html = new StringBuilder("""
                <!doctype html>
                <html lang="en">
                <head>
                  <meta charset="UTF-8">
                  <meta name="viewport" content="width=device-width, initial-scale=1">
                  <title>TestNG Results</title>
                  <style>
                    body { font: 14px Arial, sans-serif; margin: 2rem; color: #24292f; }
                    h1 { margin-bottom: 1rem; }
                    .summary { display: flex; gap: 1rem; margin-bottom: 1.5rem; }
                    .summary span { padding: .6rem 1rem; background: #f6f8fa; border-radius: 4px; }
                    table { width: 100%; border-collapse: collapse; }
                    th, td { padding: .65rem; border: 1px solid #d0d7de; text-align: left; }
                    th { background: #f6f8fa; }
                    .passed { color: #1a7f37; }
                    .failed { color: #cf222e; }
                    .skipped { color: #9a6700; }
                  </style>
                </head>
                <body>
                  <h1>TestNG Results</h1>
                  <div class="summary">
                """);
        html.append("<span>Passed: ").append(passed.size()).append("</span>")
                .append("<span>Failed: ").append(failed.size()).append("</span>")
                .append("<span>Skipped: ").append(skipped.size()).append("</span>")
                .append("</div><table><thead><tr>")
                .append("<th>Test</th><th>Status</th><th>Duration</th><th>Failure</th>")
                .append("</tr></thead><tbody>");

        appendResults(html, passed, "Passed", "passed");
        appendResults(html, failed, "Failed", "failed");
        appendResults(html, skipped, "Skipped", "skipped");

        return html.append("</tbody></table></body></html>").toString();
    }

    private void appendResults(
            StringBuilder html, List<ITestResult> results, String status, String cssClass) {

        for (ITestResult result : results) {
            html.append("<tr><td>")
                    .append(escape(result.getMethod().getRealClass().getSimpleName()))
                    .append(".")
                    .append(escape(result.getMethod().getMethodName()))
                    .append("</td><td class=\"")
                    .append(cssClass)
                    .append("\">")
                    .append(status)
                    .append("</td><td>")
                    .append(Math.max(0, result.getEndMillis() - result.getStartMillis()))
                    .append(" ms</td><td>");

            if (result.getThrowable() != null) {
                html.append(escape(result.getThrowable().getClass().getSimpleName()))
                        .append(": ")
                        .append(escape(result.getThrowable().getMessage()));
            }

            html.append("</td></tr>");
        }
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
