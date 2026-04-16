package com.example;

import java.util.List;
import java.util.ArrayList;

/**
 * Sample Java class demonstrating data structures
 */
public class DataStructuresDemo {

    private List<String> items;

    public DataStructuresDemo() {
        this.items = new ArrayList<>();
    }

    public void addItem(String item) {
        items.add(item);
    }

    public List<String> getItems() {
        return new ArrayList<>(items);
    }

    public int size() {
        return items.size();
    }

    // Binary search implementation
    public static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}