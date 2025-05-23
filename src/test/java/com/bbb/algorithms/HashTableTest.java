package com.bbb.algorithms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HashTableTest {
    HashTable table;

    @BeforeEach
    void setUp() {
        table = new HashTable(5);
    }

    @Test
    void putAndGetTest() {
        table.put("key1", 100);
        table.put("key2", 200);

        assertEquals(100, table.get("key1"));
        assertEquals(200, table.get("key2"));
        assertEquals(-1, table.get("key3"));
    }

    @Test
    void overwriteValueTest() {
        table.put("test", 1);
        table.put("test", 99);

        assertEquals(99, table.get("test"));
    }

    @Test
    void removeKeyTest() {
        table.put("key1", 10);

        assertEquals(10, table.remove("key1"));
        assertEquals(-1, table.get("key1"));
    }

    @Test
    void containsKeyTest() {
        table.put("a", 1);

        assertTrue(table.containsKey("a"));
        assertFalse(table.containsKey("b"));
    }

    @Test
    void collisionTest() {
        table = new HashTable(1);

        table.put("a", 100);
        table.put("k", 200);

        assertTrue(table.containsKey("a"));
        assertTrue(table.containsKey("k"));

        assertEquals(100, table.remove("a"));
        assertEquals(-1, table.get("a"));
        assertEquals(200, table.get("k"));
    }

    @Test
    void removeMiddleNodeTest() {
        table = new HashTable(1);

        table.put("a", 100);
        table.put("b", 200);
        table.put("c", 300);

        assertEquals(200, table.remove("b"));
        assertEquals(100, table.get("a"));
        assertEquals(-1, table.get("b"));
        assertEquals(300, table.get("c"));
    }

    @Test
    void removeNonExistKeyTest() {
        assertEquals(-1, table.remove("undefined"));
    }
}
