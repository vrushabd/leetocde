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
        Set<Integer> s = new LinkedHashSet<>();
        ListNode cur = head;
        
        int count = 0;
        while(cur!=null){
            s.add(cur.val);
            cur = cur.next;
           count++;
        }
        if(count==0)
        return head;
        List<Integer> l = new ArrayList<>(s);
        ListNode a = new ListNode(l.get(0));
        cur = a;
        for(int i=1;i<l.size();i++){
            ListNode temp = new ListNode(l.get(i));
            cur.next = temp;
            cur = cur.next;
        }
   
        return a;
      
    }
}