package com.javarush.task.task19.task1918;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* 
Знакомство с тегами
*/

public class Solution {
    public static void main(String[] args) {
        String fileName = null;
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in))) {
            fileName = bufferedReader.readLine();
        } catch (IOException ignore) {
        }

        StringBuilder readFileContent = new StringBuilder();
        try (BufferedReader fileReader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                readFileContent.append(line);
            }
        } catch (IOException ignore) {
        }

        String fileContent = readFileContent.toString();

        String tag = args[0];
        String openedTag = "<" + tag;
        String closedTag = "</" + tag;
        int openedTagIndex = fileContent.indexOf(openedTag);
        int closedTagIndex = fileContent.indexOf(closedTag);
        ArrayList<Integer> openedTagsIndexes = new ArrayList<>();
        ArrayList<Integer> closedTagsIndexes = new ArrayList<>();

        while (openedTagIndex != -1) {
            openedTagsIndexes.add(openedTagIndex);
            openedTagIndex = fileContent.indexOf(openedTag, openedTagIndex + 1);
        }
        while (closedTagIndex != -1) {
            closedTagsIndexes.add(closedTagIndex + tag.length() + 3);
            closedTagIndex = fileContent.indexOf(closedTag, closedTagIndex + 1);
        }

        Stack<String> stack = new Stack<>();
        for (int i = openedTagsIndexes.size() - 1; i >=0; i--) {
            stack.push(fileContent.substring(openedTagsIndexes.get(i), getNextClosedTag(closedTagsIndexes, openedTagsIndexes.get(i))));
        }

        while (stack.size() > 0) {
            System.out.println(stack.pop());
        }
    }

    private static int getNextClosedTag(ArrayList<Integer> closedTagsIndexes, Integer openedTagIndex) {
        Iterator<Integer> it = closedTagsIndexes.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next > openedTagIndex) {
                it.remove();
                return next;
            }
        }
        return 0;
    }
}
