package com.javarush.task.task19.task1908;

import java.io.*;
import java.util.ArrayList;

/* 
Выделяем числа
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
                String[] splitLine = line.split("\\s+");
                for (String word : splitLine) {
                    try {
                        int num = Integer.parseInt(word);
                        writerFile.write(num + " ");
                    } catch (Exception ignore) {
                        /*NOP*/
                    }
                }
            }
        }
    }
}
