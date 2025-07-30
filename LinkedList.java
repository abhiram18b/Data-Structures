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

    public static void main(String[] args) {
        int arr[] = { 12, 5, 6, 8 };
        Node head = convertArrayToLinkedList(arr);
        System.out.println(head.data);
        printLinkedList(head);
        int len = lengthOfLinkedList(head);
        System.out.println(len);
        boolean isPresent = checkIfPresent(head, 9);
        System.out.println(isPresent);
    }
}