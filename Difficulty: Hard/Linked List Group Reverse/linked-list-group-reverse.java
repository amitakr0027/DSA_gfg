/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int key)
    {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node reverseKGroup(Node head, int k) {
        // code here
        Node curr = head;
              Node prev = null;
              Node next = null;

              int count = 0;

              // Reverse k nodes
              while (curr != null && count < k) {
                  next = curr.next;
                  curr.next = prev;

                  prev = curr;
                  curr = next;

                  count++;
              }

              // Connect remaining groups
              if (next != null) {
                  head.next = reverseKGroup(next, k);
              }

              return prev;
    }
}