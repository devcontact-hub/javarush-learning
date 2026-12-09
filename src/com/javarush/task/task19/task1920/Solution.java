package com.javarush.task.task19.task1920;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import java.util.TreeMap;
import java.util.TreeSet;

/* 
Самый богатый
*/

public class Solution {
    public static void main(String[] args) {
        TreeMap<String, Double> salary = new TreeMap<>();

        String fileName = args[0];

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            String[] splitLine;
            String line;
            Double currentValue;
            while ((line = bufferedReader.readLine()) != null) {
                splitLine = line.split(" ");
                String name = splitLine[0];
                double value = Double.parseDouble(splitLine[1]);
                if (salary.containsKey(name)) {
                    currentValue = salary.get(name);
                    salary.put(name, currentValue + value);
                } else {
                    salary.put(name, value);
                }
            }
        } catch (IOException ignore) {
            /* NON */
        }

        double maxSalary = Collections.max(salary.values());

        for (String name : salary.keySet()) {
            if (salary.get(name) == maxSalary) {
                System.out.println(name);
            }
        }
    }
}
