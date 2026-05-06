package wk8;

import java.io.*;
import java.util.*;

public class q3 {
    public static void main(String[] args) {
        q3 nf = new q3();
        List<Integer> numbers = nf.read("numbers.txt");
        nf.write(nf.getEven(numbers), "even.txt");
        nf.write(nf.getOdd(numbers), "odd.txt");
    }

    public List<Integer> read(String filePath) {
        List<Integer> numbers = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return numbers;
    }

    public List<Integer> getEven(List<Integer> numbers) {
        List<Integer> even = new ArrayList<>();
        for (int n : numbers) {
            if (n % 2 == 0) even.add(n);
        }
        return even;
    }

    public List<Integer> getOdd(List<Integer> numbers) {
        List<Integer> odd = new ArrayList<>();
        for (int n : numbers) {
            if (n % 2 != 0) odd.add(n);
        }
        return odd;
    }

    public void write(List<Integer> numbers, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (int n : numbers) {
                writer.print(n + " ");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}