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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        Map<Integer,Integer> h = new HashMap<>();
        int count = 0;
        ArrayList<Integer> l = new ArrayList<>();
        while(cur!=null){
            h.put(cur.val,h.getOrDefault(cur.val,0)+1);
            l.add(cur.val);
            count++;
            cur = cur.next;
        }
        ListNode a = null;
         cur = a;
        for(int i=0;i<l.size();i++){
            if(h.get(l.get(i))<=1){
                if(a == null){
                    ListNode temp = new ListNode(l.get(i));
                    cur = temp;
                    a = temp;
                }
                else{
                      ListNode temp = new ListNode(l.get(i));
                      cur.next = temp;
                      cur = temp;
                }
            }


    }return a;
}
}