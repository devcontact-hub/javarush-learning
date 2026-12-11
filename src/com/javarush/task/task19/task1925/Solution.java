package com.javarush.task.task19.task1925;

import java.io.*;
import java.util.ArrayList;

/* 
Длинные слова
*/

public class Solution {
    public static void main(String[] args) {
        String fileName1 = args[0];
        String fileName2 = args[1];

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName1));
             FileWriter writer = new FileWriter(fileName2)) {
            String line;
            StringBuilder stringBuilder = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                String[] words = line.split(" ");
                for (String word : words) {
                    if (word.length() > 6) {
                        if (stringBuilder.length() > 0) {
                            stringBuilder.append(",");
                        }
                        stringBuilder.append(word);
                    }
                }
            }
            writer.write(stringBuilder.toString());
        } catch (IOException ignore) {
            /* NOP */
        }
    }
}
