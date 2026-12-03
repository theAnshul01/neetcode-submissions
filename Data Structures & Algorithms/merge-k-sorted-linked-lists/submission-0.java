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
    public ListNode mergeKLists(ListNode[] lists) {
        List<Integer> nodeList = new ArrayList<>();

        for(int i = 0; i < lists.length; i++){
            ListNode curr = lists[i];
            while(curr != null){
                nodeList.add(curr.val);
                curr = curr.next;
            }
        }

        Collections.sort(nodeList);

        ListNode dummyHead = new ListNode();
        ListNode dummy = dummyHead;
        for(int i = 0; i < nodeList.size(); i++){
            ListNode node = new ListNode(nodeList.get(i));
            dummy.next = node;
            dummy = dummy.next;
        }

        return dummyHead.next;
    }
}
