class QueueArray {

    int queue[] = new int[5];
    int front = -1;
    int rear = -1;

    // Enqueue Operation
    void enqueue(int data) {

        if (rear == queue.length - 1) {
            System.out.println("Queue Overflow");
            return;
        }

        if (front == -1) {
            front = 0;
        }

        rear++;
        queue[rear] = data;

        System.out.println(data + " inserted");
    }

    // Dequeue Operation
    void dequeue() {

        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println(queue[front] + " deleted");

        front++;
    }

    // Peek Operation
    void peek() {

        if (front == -1 || front > rear) {
            System.out.println("Queue Empty");
            return;
        }

        System.out.println("Front Element = " + queue[front]);
    }

    // Display Operation
    void display() {

        if (front == -1 || front > rear) {
            System.out.println("Queue Empty");
            return;
        }

        System.out.print("Queue Elements: ");

        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    // Main Method
    public static void main(String args[]) {

        QueueArray q = new QueueArray();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();

        q.display();

        q.peek();
    }
}