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

    public static void main(String[] args) {
        int arr[] = { 12, 5, 6, 8 };
        Node head = convertArrayToLinkedList(arr);
        System.out.println(head.data);
    }
}