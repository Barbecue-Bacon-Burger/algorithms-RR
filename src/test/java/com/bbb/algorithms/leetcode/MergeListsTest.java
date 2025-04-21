package com.bbb.algorithms.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MergeListsTest {
    static private MergeLists mergeLists;

    @BeforeEach
    void setUp() {
        mergeLists = new MergeLists();
    }

    @Test
    public void mergeNormalListsTest() {
        MergeLists.ListNode l1 = createList(new int[]{1, 2, 4});
        MergeLists.ListNode l2 = createList(new int[]{1, 3, 4});

        MergeLists.ListNode result = mergeLists.mergeTwoLists(l1, l2);

        assertEquals("1 1 2 3 4 4", listToString(result));
    }

    @Test
    public void firstListEmptyTest() {
        MergeLists.ListNode l1 = null;
        MergeLists.ListNode l2 = createList(new int[]{0});

        MergeLists.ListNode result = mergeLists.mergeTwoLists(l1, l2);

        assertEquals("0", listToString(result));
    }

    @Test
    public void secondListEmptyTest() {
        MergeLists.ListNode l1 = createList(new int[]{5});
        MergeLists.ListNode l2 = null;

        MergeLists.ListNode result = mergeLists.mergeTwoLists(l1, l2);

        assertEquals("5", listToString(result));
    }

    @Test
    public void bothListsEmptyTest() {
        MergeLists.ListNode l1 = null;
        MergeLists.ListNode l2 = null;

        MergeLists.ListNode result = mergeLists.mergeTwoLists(l1, l2);

        assertNull(result);
    }

    @Test
    public void allSameElementsTest() {
        MergeLists.ListNode l1 = createList(new int[]{2, 2, 2});
        MergeLists.ListNode l2 = createList(new int[]{2, 2});

        MergeLists.ListNode result = mergeLists.mergeTwoLists(l1, l2);

        assertEquals("2 2 2 2 2", listToString(result));
    }

    /**
     * Auxiliary method for creating a linked list from an array
     */
    private MergeLists.ListNode createList(int[] values) {
        MergeLists.ListNode dummy = mergeLists.new ListNode(0);
        MergeLists.ListNode current = dummy;
        for (int val : values) {
            current.next = mergeLists.new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    /**
     * Auxiliary method for converting a list to a string
     */
    private String listToString(MergeLists.ListNode head) {
        StringBuilder sb = new StringBuilder();
        while (head != null) {
            sb.append(head.val).append(" ");
            head = head.next;
        }
        return sb.toString().trim();
    }
}
