class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class QueueLinkedList {

    Node front = null;
    Node rear = null;

    // Enqueue Operation
    void enqueue(int data) {

        Node newNode = new Node(data);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(data + " inserted");
    }

    // Dequeue Operation
    void dequeue() {

        if (front == null) {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println(front.data + " deleted");

        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    // Peek Operation
    void peek() {

        if (front == null) {
            System.out.println("Queue Empty");
            return;
        }

        System.out.println("Front Element = " + front.data);
    }

    // Display Operation
    void display() {

        if (front == null) {
            System.out.println("Queue Empty");
            return;
        }

        Node temp = front;

        System.out.print("Queue Elements: ");

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    // Main Method
    public static void main(String args[]) {

        QueueLinkedList q = new QueueLinkedList();

        q.enqueue(100);
        q.enqueue(200);
        q.enqueue(300);

        q.display();

        q.dequeue();

        q.display();

        q.peek();
    }
}