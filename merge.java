class Solution {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    // Your original method (kept intact)
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        if (list1 != null) current.next = list1;
        else current.next = list2;

        return dummy.next;
    }

    // Trace version: prints each step of the merge
    public static ListNode mergeTwoListsWithTrace(ListNode list1, ListNode list2) {
        System.out.println("=== START MERGE TRACE ===");
        System.out.println("list1: " + toString(list1));
        System.out.println("list2: " + toString(list2));
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;
        int step = 0;

        while (list1 != null && list2 != null) {
            step++;
            System.out.printf("Step %d: compare list1=%d and list2=%d -> ",
                              step, list1.val, list2.val);
            if (list1.val < list2.val) {
                System.out.printf("pick list1(%d)%n", list1.val);
                current.next = list1;
                list1 = list1.next;
            } else {
                System.out.printf("pick list2(%d)%n", list2.val);
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
            System.out.println("Merged so far: " + toString(dummy.next));
        }

        if (list1 != null) {
            System.out.println("Attach remaining list1: " + toString(list1));
            current.next = list1;
        } else if (list2 != null) {
            System.out.println("Attach remaining list2: " + toString(list2));
            current.next = list2;
        } else {
            System.out.println("No remaining nodes to attach.");
        }

        System.out.println("FINAL: " + toString(dummy.next));
        System.out.println("=== END MERGE TRACE ===");
        return dummy.next;
    }

    // Helpers
    static ListNode build(int... a) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : a) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    static String toString(ListNode head) {
        if (head == null) return "(empty)";
        StringBuilder sb = new StringBuilder();
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(" -> ");
            head = head.next;
        }
        return sb.toString();
    }

    // Demo
    public static void main(String[] args) {
        ListNode l1 = build(1, 1, 2, 4, 9);
        ListNode l2 = build(1, 3, 4, 10);
        mergeTwoListsWithTrace(l1, l2);
    }
}