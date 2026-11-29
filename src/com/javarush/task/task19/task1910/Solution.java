package com.javarush.task.task19.task1910;

import java.io.*;
import java.util.ArrayList;

/* 
Пунктуация
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        String fileInput;
        String fileOutput;
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in))) {
            fileInput = bufferedReader.readLine();
            fileOutput = bufferedReader.readLine();
        }

        try (BufferedReader readerFile = new BufferedReader(new FileReader(fileInput));
             BufferedWriter writerFile = new BufferedWriter(new FileWriter(fileOutput))) {
            String line;
            while ((line = readerFile.readLine()) != null) {
                String replaceLine = line.replaceAll("\\p{P}+", "");
                writerFile.write(replaceLine);
            }
        }
    }
}
