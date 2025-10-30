package com.example.midterm_sofiia_beliak;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class DataStore {
    public static final ArrayList<Integer> history = new ArrayList<>();
    public static final Map<Integer, ArrayList<String>> tables = new HashMap<>();
    public static void addNumber(int n, ArrayList<String> table) {
        if (!history.contains(n)) {
            history.add(n);
        }
        tables.put(n, new ArrayList<>(table));
    }
}