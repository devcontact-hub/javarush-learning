package com.javarush.task.task19.task1921;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

/* 
Хуан Хуанович
*/

public class Solution {
    public static final List<Person> PEOPLE = new ArrayList<Person>();

    public static void main(String[] args) {
        String fileName = args[0];


        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] splitLine = line.split(" ");
                StringBuilder name = new StringBuilder();
                for (int i = 0; i < splitLine.length - 3; i++) {
                    name.append(splitLine[i]).append(" ");
                }
                int year = Integer.parseInt(splitLine[splitLine.length - 1]);
                int month = Integer.parseInt(splitLine[splitLine.length - 2]);
                int day = Integer.parseInt(splitLine[splitLine.length - 3]);
                Calendar birthDay = new GregorianCalendar(year, month - 1, day);
                PEOPLE.add(new Person(name.toString().trim(), birthDay.getTime()));
            }
        } catch (IOException ignore) {
            /* NOP */
        }


    }
}
