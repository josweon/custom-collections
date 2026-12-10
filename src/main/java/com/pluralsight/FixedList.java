package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {
    private final List<T> items;
    private final int maxSize;

    public FixedList(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("maxSize must be positive");
        }
        this.maxSize = maxSize;
        items = new ArrayList<>(maxSize);
    }

    public boolean add(T item) {
        if (this.items.size() >= this.maxSize) {
            System.out.printf("Cannot add %s : List is already full%n" ,item.toString());
            return false;
        }
        return this.items.add(item);
    }

    public List<T> getItems() {
        return this.items;
    }
}
