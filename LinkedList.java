class LinkedList {

    public static Node convertArrayToLinkedList(int[] arr) {
        int n = arr.length;
        Node head = new Node(arr[0]);
        Node currNode = head;
        for (int i = 1; i < n; i++) {
            Node newNode = new Node(arr[i]);
            currNode.next = newNode;
            currNode = newNode;
        }
        return head;
    }

    public static void printLinkedList(Node node) {
        Node currNode = node;
        while (currNode != null) {
            System.out.print(currNode.data + "->");
            currNode = currNode.next;
        }
        System.err.println("null");

    }

    public static int lengthOfLinkedList(Node node) {
        int count = 0;
        Node currNode = node;
        while (currNode != null) {
            count++;
            currNode = currNode.next;
        }
        return count;
    }

    public static boolean checkIfPresent(Node node, int val) {
        Node currNode = node;
        while (currNode != null) {
            if (currNode.data == val)
                return true;
            currNode = currNode.next;
        }
        return false;
    }

    public static Node deleteHeadInLinkedList(Node head) {
        if (head == null) {
            return head;
        }
        head = head.next;
        return head;
    }

    public static Node deleteTailInLinkeList(Node head) {
        if (head == null || head.next == null) {
            return null;
        }
        Node currNode = head;
        while (currNode.next.next != null) {
            currNode = currNode.next;
        }
        currNode.next = null;
        return head;
    }

    public static Node deleteKthElementInLinkedList(Node head, int k) {
        if (head == null) {
            return head;
        }
        if (k == 1) {
            head = head.next;
            return head;
        }
        Node prev = head, currNode = head.next;
        int count = 1;
        while (currNode != null) {
            count++;
            if (count == k) {
                prev.next = prev.next.next;
                break;
            }
            prev = currNode;
            currNode = currNode.next;
        }
        return head;
    }

    public static Node deleteElementInLinkedListByValue(Node head, int val) {
        if (head == null)
            return head;
        if (head.data == val) {
            head = head.next;
            return head;
        }
        Node prev = head, currNode = head.next;

        while (currNode != null) {
            if (currNode.data == val) {
                prev.next = prev.next.next;
                break;
            }
            prev = currNode;
            currNode = currNode.next;
        }
        return head;

    }

    public static void main(String[] args) {
        int arr[] = { 12, 5, 6, 8 };
        Node head = convertArrayToLinkedList(arr);
        // System.out.println(head.data);
        printLinkedList(head);

        // to get length

        int len = lengthOfLinkedList(head);
        System.out.println(len);

        // to check value is present in linked list or not

        boolean isPresent = checkIfPresent(head, 9);
        System.out.println(isPresent);

        // --------------Deletion in liked list -------------------

        // to delete head

        head = deleteHeadInLinkedList(head); // we will get newhead after deleting
        printLinkedList(head);

        // to delete tail

        head = deleteTailInLinkeList(head);
        printLinkedList(head);

        // to delete kth element

        head = deleteKthElementInLinkedList(head, 3);
        printLinkedList(head);

        // to delete element by value

        head = deleteElementInLinkedListByValue(head, 8);
        printLinkedList(head);

    }
}