package hust.soict.dsai.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NoGarbage {
    public static void main (String[] args) throws IOException {
        String filename = "../test.exe";
        byte[] inputByte = {0};
        long startTime, endTime;

        inputByte = Files.readAllBytes((Paths.get(filename)));
        startTime = System.nanoTime();
        StringBuilder outputStringBuilder = new StringBuilder();
        for (byte b : inputByte) {
            outputStringBuilder.append((char)b);
        }
        endTime = System.nanoTime();
        System.out.println(endTime - startTime);
    }
}
