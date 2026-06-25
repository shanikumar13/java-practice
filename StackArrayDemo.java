package stackqueuse;

import java.util.Scanner;

class StackArray {
     int maxSize;
     int[] arr;
     int top;
    
    // Constructor
    public StackArray(int size) {
        maxSize = size;
        arr = new int[maxSize];
        top = -1;
    }
    
    // Check if stack is empty
    public boolean isEmpty() {
        return (top == -1);
    }
    
    // Check if stack is full
    public boolean isFull() {
        return (top == maxSize - 1);
    }
    
    // Push operation
    public void push(int data) {
        if (isFull()) {
            System.out.println("Stack Overflow! Cannot push " + data);
        } else {
            arr[++top] = data;
            System.out.println("Pushed: " + data);
        }
    }
    
    // Pop operation
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop");
            return -1;
        } else {
            int popped = arr[top--];
            System.out.println("Popped: " + popped);
            return popped;
        }
    }
    
    // Peek operation (top element)
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            System.out.println("Top element: " + arr[top]);
            return arr[top];
        }
    }
    
    // Display stack
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack (top to bottom): ");
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class StackArrayDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StackArray stack = new StackArray(5); // Stack of size 5
        
        int choice, data;
        
        System.out.println("=== STACK OPERATIONS USING ARRAY ===");
        
        do {
            System.out.println("\n1. Push\n2. Pop\n3. Peek\n4. Display\n5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter data to push: ");
                    data = scanner.nextInt();
                    stack.push(data);
                    break;
                    
                case 2:
                    stack.pop();
                    break;
                    
                case 3:
                    stack.peek();
                    break;
                    
                case 4:
                    stack.display();
                    break;
                    
                case 5:
                    System.out.println("Exiting...");
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
        
        scanner.close();
    }
}