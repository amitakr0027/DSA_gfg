/* Structure of circular linked list node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
   public void printList(Node head) {
           // code here
           print(head,head);

       }
      public static void print(Node curr,Node head){

           if(head==null) {
               return;
           }
           System.out.print(curr.data + " ");
           if(curr.next==head) {
               return;
           }
           print(curr.next,head);
       }
}