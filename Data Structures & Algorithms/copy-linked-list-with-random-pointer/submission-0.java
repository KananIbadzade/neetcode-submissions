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
         if (head == null) return null;

        // Step 1: Create all nodes and build mapping
        Map<Node, Node> map = new HashMap<>();
        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val)); // actual copy
            curr = curr.next;
        }

        // Step 2: Set .next and .random using the map
        curr = head;
        while (curr != null) {
            Node copy = map.get(curr);
            copy.next = map.get(curr.next);     // may be null
            copy.random = map.get(curr.random); // may be null
            curr = curr.next;
        }

        return map.get(head);
    }
}
