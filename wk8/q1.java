package wk8;

import java.io.*;

public class q1 {

    public static void main(String[] args) {
        String source = "one.txt";
        String target = "two.txt";

        try (
            BufferedInputStream  in  = new BufferedInputStream(new FileInputStream(source));
            BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(target))
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            System.out.println("File copied successfully from one.txt → two.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}