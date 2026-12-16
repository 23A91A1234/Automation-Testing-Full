package FileHandlingProject;

import jdk.jfr.Percentage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TestResult {
    public static double  Percentage(int pass,int totalcases)
    {
        return ((double)(pass)/(double)(totalcases))*100.0;
    }

    public static void main(String[] args) throws IOException {
        File file = new File("FileHandlingProject/testResults");
        if (!file.exists()) {
            throw new FileNotFoundException("Please provide crct File");
        }
        int testcases = 0, passed = 0, failed = 0, skipped = 0;
        String line;
        List<String> FailedData = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file))) {
            while ((line = br.readLine()) != null) {
                String[] arr=line.split(",");
                String status=arr[2].trim();
                testcases++;
                if (status.equals("PASS")) passed++;
                else if (status.equals("FAIL")) {
                    failed++;
                    FailedData.add(arr[0] + " - " + arr[1]);
                } else if (status.equals("SKIP")) skipped++;
            }
        }
        File Destination = new File("FileHandlingProject/summaryReport");
        try( BufferedWriter bw = new BufferedWriter(new FileWriter(Destination))) {
            bw.write("===============TEST EXECUTION REPORT================\n\n");
            bw.write("Total Test Cases : " + testcases + "\n");
            bw.write("Passed : " + passed + "\n");
            bw.write("Failed : " + failed + "\n");
            bw.write("Skipped: " + skipped + "\n");
            bw.write("Pass Percentage : " + Percentage(passed, testcases) + "\n");
            bw.write("========== FAILED TEST CASES ========\n\n");
            for (int i = 0; i < FailedData.size(); i++) {
                bw.write(FailedData.get(i) + "\n");
            }
            bw.write("========== END OF REPORT ========\n");
        }
    }
}
