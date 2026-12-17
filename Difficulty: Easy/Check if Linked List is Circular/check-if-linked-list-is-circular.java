/* Linked List Node Structure
class Node
{
    int data;
    Node next;
    Node(int d)
    {
        data = d;
        next = null;
    }
}
*/

class Solution {
    boolean isCircular(Node head) {
        // code here
        if(head==null) return true;
        Node temp = head;
         
         while(temp!=null && temp.next!=head){
             temp=temp.next;
             if(temp==null) return false;
             
         }
         return true;
         
    }
}