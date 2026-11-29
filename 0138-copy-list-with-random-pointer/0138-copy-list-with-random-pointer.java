/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return head;

        // step1: clones nodes add (travel and add clone node)
        Node temp = head;
        while (temp != null) {
            Node cloneNode = new Node(temp.val);
            cloneNode.next = temp.next;
            temp.next = cloneNode;
            temp = cloneNode.next;
        }

        // step2: copy random pointers
        temp = head;
        while (temp != null) {
            Node oldNode = temp;
            Node newNode = temp.next;
            // obervation: newNode ka random = oldNode ke random ka next
            if (oldNode.random != null) {
                newNode.random = oldNode.random.next;
            }
            // temp ko move krna pdega aage
            temp = newNode.next;
        }

        // step3: detach the LL
        temp = head;
        Node ansListHead = head.next;

        while (temp != null) {
            Node oldNode = temp;
            Node cloneNode = temp.next;
            // detach ka logic
            oldNode.next = cloneNode.next;
            if (cloneNode.next != null) {
                cloneNode.next = cloneNode.next.next;
            }
            // temp ko move kro
            temp = temp.next;
        }

        // return modified head
        return ansListHead;
        
    }
}