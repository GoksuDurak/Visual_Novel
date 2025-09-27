public class SingleLinkedList {
    private Node head;

    public class Node {
        Object data;
        Node next;

        public Node(Object data) {
            this.data = data;
            next = null;
        }

        public Object getData() {
            return data;
        }

        public void setData(Object data) {
            this.data = data;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
    }

    public SingleLinkedList() {
        head = null;
    }

    public void addElement(Object data) {
        if (head == null) {
            head = new Node(data);
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.setNext(new Node(data));
    }

    public Object getValue(int pos) {
        if (head == null) {
            System.out.println("List is empty");
            return null;
        }
        Node current = head;
        int index = 0;
        while (current.next != null) {
            current = current.next;
            index++;
            if (pos == index) {
                break;
            }
        }
        return current.data;
    }

    public void removeElement(int index) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (index == 0) {
            head = head.next;
            return;
        }

        Node current = head;
        for (int i = 0; i < index - 1; i++) {
           if(current.next == null) return;
           current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    public void display() {
        Node current = head;
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }

    public int size() {
        Node current = head;
        if (head == null) {
            return -1;
        }
        int count = 0;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
}
