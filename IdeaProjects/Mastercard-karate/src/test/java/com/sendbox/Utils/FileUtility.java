package com.sendbox.Utils;

import java.io.*;
import java.nio.file.*;

public class FileUtility {

    public static String readFileAsString(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    public static void writeToFile(String filePath, String content) throws IOException {
        Files.write(Paths.get(filePath), content.getBytes(), StandardOpenOption.CREATE);
    }

    public static boolean deleteFile(String filePath) {
        return new File(filePath).delete();
    }
}