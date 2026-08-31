/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        // i have to know that which is the first True node , its next T node and the last T node
        // min = next - first
        // max = last - first

        if (head.next.next == null) {
            return new int[]{-1, -1};
        }

        int[] arr = new int[2];

        ListNode prev = head;
        ListNode current = head.next;

        int firstCriticalNode = -1;
        int lastCriticalNode = -1;
        int minDistance = Integer.MAX_VALUE;

        int index = 2;
        int count = 0;      //how many critical nodes found so far.

        while (current != null && current.next != null) {

            int prevVal = prev.val;
            int currentVal = current.val;
            int nextVal = current.next.val;

            if ((prevVal < currentVal && currentVal > nextVal) || (prevVal > currentVal && currentVal < nextVal)) {
                count++;

                if (count == 1) {
                    firstCriticalNode = index;
                } else {
                    minDistance = Math.min(minDistance, index - lastCriticalNode);
                }

                lastCriticalNode = index;
            }

            prev = current;
            current = current.next;
            index++;
        }

        if (count<2) {
            return new int[]{-1, -1};
        }


        // arr[0] = Math.min(nextCriticalNode - firstCriticalNode, lastCriticalNode - nextCriticalNode);
        arr[0] = minDistance;
        arr[1] = lastCriticalNode - firstCriticalNode;

        return arr;


    }
}
