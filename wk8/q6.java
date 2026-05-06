package wk8;

import java.io.*;
import java.util.*;

public class q6 {
    public static void main(String[] args) throws IOException {
        String inputFile  = "products.txt";
        String outputFile = "product_averages.csv";

        Map<String, List<Double>> productMap = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(";");
                String product = parts[0].trim();
                double price   = Double.parseDouble(parts[1].trim().replace(",", ""));

                productMap.computeIfAbsent(product, k -> new ArrayList<>()).add(price);
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            bw.write("Product,AveragePrice");
            bw.newLine();

            for (Map.Entry<String, List<Double>> entry : productMap.entrySet()) {
                String product = entry.getKey();
                List<Double> prices = entry.getValue();
                double avg = prices.stream().mapToDouble(Double::doubleValue).average().orElse(0);
                bw.write(product + "," + String.format("%.2f", avg));
                bw.newLine();
                System.out.printf("%-15s -> Average: %.2f%n", product, avg);
            }
        }

        System.out.println("\nAverages exported to " + outputFile);
    }
}