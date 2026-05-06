package wk8;

import java.io.*;
import java.util.*;

public class q7 {
    public static void main(String[] args) throws IOException {
        String csvFile = "students.csv";

        List<String> headers = new ArrayList<>();
        Map<String, List<String>> columnData = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            String headerLine = br.readLine();
            if (headerLine == null) {
                System.out.println("CSV file is empty.");
                return;
            }
            String[] headerArr = headerLine.split(",");
            for (String h : headerArr) {
                String key = h.trim();
                headers.add(key);
                columnData.put(key, new ArrayList<>());
            }
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] values = line.split(",", headers.size());
                for (int i = 0; i < headers.size(); i++) {
                    String val = (i < values.length) ? values[i].trim() : "";
                    columnData.get(headers.get(i)).add(val);
                }
            }
        }
        for (String header : headers) {
            String fileName = header.toUpperCase().replace(" ", "_") + ".txt";
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
                for (String value : columnData.get(header)) {
                    bw.write(value);
                    bw.newLine();
                }
            }
            System.out.println("Created: " + fileName
                    + " → " + columnData.get(header));
        }

        System.out.println("\nAll column files created successfully.");
    }
}