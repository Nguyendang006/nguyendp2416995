package hust.soict.dsai.garbage;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class GarbageCreator {
    public static void main (String[] args) throws IOException {
        String filename = "../test.exe";
        byte[] inputByte = {0};
        long startTime, endTime;

        inputByte = Files.readAllBytes((Paths.get(filename)));
        startTime = System.nanoTime();
        String outputString = "";
        for (byte b : inputByte) {
            outputString += (char) b;
        }
        endTime = System.nanoTime();
        System.out.println(endTime - startTime);
    }
}