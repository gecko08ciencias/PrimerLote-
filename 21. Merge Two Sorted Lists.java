//21.merge two sorted lists
class Solution {
    
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode inicio = new ListNode(0);
        ListNode cola = inicio;
        while(list1 != null && list2 != null){
        if(list1.val <= list2.val){
         cola.next = list1;
         list1 = list1.next;
         cola = cola.next;
        }else{
         cola.next = list2;
         list2 = list2.next;
         cola = cola.next;

        }
        
        
        }
        if(list1 != null){
            cola.next = list1;

        }else if(list2 != null){
            cola.next = list2;
        }
        return inicio.next;

    }
}
