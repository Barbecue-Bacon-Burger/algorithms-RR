package com.bbb.algorithms;

public class HashTable {
    static private class Node {
        String key;
        int value;
        Node next;

        Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final Node[] table; // declare array for table
    private final int capacity; // declare variable for table size

    public HashTable(int capacity) {
        this.capacity = capacity;
        table = new Node[this.capacity]; // create table array with passed capacity
    }

    private int hash(String key) {
        int hashIndex = 0;
        for (int i = 0; i < key.length(); i++) {
            hashIndex = (hashIndex * 31 + key.charAt(i)) % capacity;
        }
        return hashIndex;
    }

    public void put(String key, int value) {
        int hashIndex = hash(key);
        Node newNode = new Node(key, value);
        // if bucket is empty, add our entry
        if (table[hashIndex] == null) {
            table[hashIndex] = newNode;
        } else {
            Node current = table[hashIndex];
            // iterate through the bucket
            while (true) {
                // entry already exists, overwrite it
                if (current.key.equals(key)) {
                    current.value = value;
                    return;
                }
                // reached the end of the bucket
                if (current.next == null) {
                    break;
                }
                current = current.next;
            }
            // add our entry as the last element of the bucket
            current.next = newNode;
        }
    }

    public int get(String key) {
        int hashIndex = hash(key);
        Node current = table[hashIndex];
        // iterate through the bucket
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return -1;
    }

    public int remove(String key) {
        int hashIndex = hash(key);
        Node current = table[hashIndex];
        Node previous = null;
        // iterate through the bucket
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    // if previous is null, it means the element to be removed is the first in the chain
                    // in this case, simply reassign the head of the list to the next element
                    table[hashIndex] = current.next;
                } else {
                    // if previous is not null, then the element to be removed is not at the beginning of the list
                    // then reassign the previous element's link to point to the element after current
                    previous.next = current.next;
                }
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return -1;
    }

    public boolean containsKey(String key) {
        int hashIndex = hash(key);
        Node current = table[hashIndex];
        while (current != null) {
            if (current.key.equals(key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
