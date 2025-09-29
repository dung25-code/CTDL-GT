public class MyLinkedList {
    public static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static void printLinkedList(Node head) {
        if (head == null) {
            System.out.println("List is empty");
        } else {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.value); // gia tri cua node hien tai
                temp = temp.next; // thao tac con tro next cua node temp tro toi phan tu tiep theo
                if (temp != null) {
                    System.out.print(" -> ");
                } else {
                    System.out.println();
                }
            }
        }
    }

    public static Node addToHead(Node headNode, int value) {
        Node newNode = new Node(value);
        if (headNode != null) {
            newNode.next = headNode; // tro new vao dau head
        }
        return newNode;
    }

    public static Node addToTail(Node headNode, int value) { // them vao cuoi danh sach
        Node newNode = new Node(value);
        if (headNode == null) {
            return newNode;
        } else {
            // B1. Di xac dinh Last node (Last node la node co lastNode.next = null)
            Node lastNode = headNode;
            while (lastNode.next != null) { // neu find lastnode la nut cuoi cung thi lastNode.next = null
                lastNode = lastNode.next;
            }
            // B2. Gan next cho lastNode = new Node
            lastNode.next = newNode; // lay tro next cua lastNode tro den newNode
        }
        return headNode;
    }

    public static Node addToIndex(Node headNode, int value, int index) {
        if (index == 0) {
            return addToHead(headNode, value);
        } else {
            // B1. Tim vi tri can them
            Node newNode = new Node(value);
            Node curNode = headNode;
            int count = 0;
            while (curNode != null) {
                if (count == index) {
                    newNode.next = curNode.next;
                    curNode.next = newNode;
                    break;
                }
                curNode = curNode.next;
                count++;
            }
        }
        return headNode;
    }

    public static Node removeAtHead(Node headNode) {
        if (headNode != null) {
            return headNode.next;
        }
        return headNode;
    }

    public static Node removeAtTail(Node headNode) {
        if (headNode == null) {
            return null;
        } else {
            // B1. Xac dinh Last va previous
            Node lastNode = headNode;
            Node preNode = null;
            while (lastNode.next != null) { // neu find lastnode la nut cuoi cung thi lastNode.next = null
                preNode = lastNode;
                lastNode = lastNode.next;
            }
            // B2. Next cua preNode tro toi null
            if (preNode == null) {
                return null;
            } else {
                preNode.next = lastNode.next;
            }
        }
        return headNode;
    }

    public static Node removeAtIndex(Node headNode, int index) {
        if (headNode == null || index < 0) {
            return null;
        }
        if (index == 0) {
            return removeAtHead(headNode);
        }
        Node curNode = headNode;
        Node preNode = null;
        int count = 0;
        boolean bIsFound = false;
        while (curNode != null) {
            if (count == index) {
                bIsFound = true;
                break;
            }
            preNode = curNode;
            curNode = curNode.next;
            count++;
        }
        if (bIsFound) {
            if (preNode == null) { // curNode is Last Node
                return null;
            } else if (curNode != null) {
                preNode.next = curNode.next;
            }
        }
        return headNode;
    }

    public static void main(String[] args) {
        Node n1 = new Node(value: 1);
        Node n2 = new Node(value: 2);
        Node n3 = new Node(value: 3);

        n1.next = n2;
        n2.next = n3;

        printLinkedList(n1);
        // printLinkedList(n2);
        // printLinkedList(n3);

        // n1 = addToHead(n1, 0);
        // printLinkedList(n1);

        // n1 = addToTail(n1, 0);
        // printLinkedList(n1);

        // n1 = addToIndex(n1, 0, 0);
        // printLinkedList(n1);

        // n1 = addToIndex(n1, 4, 0);
        // printLinkedList(n1);

        // n1 = addToIndex(n1, 1, 1);
        // printLinkedList(n1);

        // n1 = removeAtHead(n1);
        // printLinkedList(n1);

        // n1 = removeAtTail(n1);
        // printLinkedList(n1);

        // n1 = removeAtIndex(n1, 0);
        // printLinkedList(n1);

        // n1 = removeAtIndex(n1, 1);
        // printLinkedList(n1);
    }
}