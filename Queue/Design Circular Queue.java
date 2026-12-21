/*
Problem: Design Circular Queue

Design your implementation of the circular queue. The circular queue is a linear
data structure in which the operations are performed based on FIFO (First In First Out)
principle, and the last position is connected back to the first position to make a circle.

Implement the MyCircularQueue class:
- MyCircularQueue(k): Initializes the object with the size of the queue to be k.
- int Front(): Gets the front item from the queue. If the queue is empty, return -1.
- int Rear(): Gets the last item from the queue. If the queue is empty, return -1.
- boolean enQueue(int value): Inserts an element into the circular queue. Return true if successful.
- boolean deQueue(): Deletes an element from the circular queue. Return true if successful.
- boolean isEmpty(): Checks whether the circular queue is empty or not.
- boolean isFull(): Checks whether the circular queue is full or not.

Source: LeetCode Problem #622
https://leetcode.com

Approaches:

1. Brute Force (Dynamic List / Shifting)
   - Idea:
     - Use a standard dynamic ArrayList with a capacity limit k.
     - Add elements to the end, and remove elements from index 0.
     - Removing from index 0 shifts all remaining elements left.

   - Time Complexity:
     - enQueue, Front, Rear, isEmpty, isFull: O(1)
     - deQueue: O(n) due to element shifting
   - Space Complexity: O(k)

2. Better (Two Pointers with -1 Sentinel)
   - Idea:
     - Use a fixed-size array of length k with front and rear pointers starting at -1.
     - Wrap pointers around using modulo arithmetic: (ptr + 1) % k.
     - Reset both pointers to -1 when the last element is removed.

   - Time Complexity: O(1) for all operations
   - Space Complexity: O(k)

3. Optimized (Array + Size Counter)
   - Idea:
     - Use a fixed-size array of length k, a front pointer (starting at 0), and a size counter.
     - Calculate rear dynamically: (front + size - 1) % k.
     - Eliminates -1 sentinel edge cases for empty/single-element states.

   - Time Complexity: O(1) for all operations
   - Space Complexity: O(k)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (ArrayList with O(n) deQueue shift)
class MyCircularQueueBrute {

    private List<Integer> list;
    private int capacity;

    public MyCircularQueueBrute(int k) {
        this.list = new ArrayList<>();
        this.capacity = k;
    }

    public boolean enQueue(int value) {
        if (isFull()) return false;
        list.add(value);
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) return false;
        list.remove(0); // O(n) shift
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : list.get(0);
    }

    public int Rear() {
        return isEmpty() ? -1 : list.get(list.size() - 1);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public boolean isFull() {
        return list.size() == capacity;
    }
}

// Approach 2: Better (Fixed Array + Two Pointers with -1 Sentinel)
class MyCircularQueueBetter {

    private int[] queue;
    private int front;
    private int rear;
    private int capacity;

    public MyCircularQueueBetter(int k) {
        this.queue = new int[k];
        this.front = -1;
        this.rear = -1;
        this.capacity = k;
    }

    public boolean enQueue(int value) {
        if (isFull()) return false;

        if (front == -1) {
            front = 0;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = value;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) return false;

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : queue[front];
    }

    public int Rear() {
        return isEmpty() ? -1 : queue[rear];
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public boolean isFull() {
        return (rear + 1) % capacity == front;
    }
}

// Approach 3: Optimized (Fixed Array + Front Pointer + Size Counter)
class MyCircularQueueOptimized {

    private int[] queue;
    private int front;
    private int size;
    private int capacity;

    public MyCircularQueueOptimized(int k) {
        this.queue = new int[k];
        this.front = 0;
        this.size = 0;
        this.capacity = k;
    }

    public boolean enQueue(int value) {
        if (isFull()) return false;

        int rear = (front + size) % capacity;
        queue[rear] = value;
        size++;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) return false;

        front = (front + 1) % capacity;
        size--;
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : queue[front];
    }

    public int Rear() {
        if (isEmpty()) return -1;
        int rear = (front + size - 1) % capacity;
        return queue[rear];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        // Testing Approach 1: Brute Force
        MyCircularQueueBrute brute = new MyCircularQueueBrute(3);
        brute.enQueue(1);
        brute.enQueue(2);
        brute.enQueue(3);
        System.out.println("Brute Force EnQueue 4 (Full): " + brute.enQueue(4)); // false
        System.out.println("Brute Force Rear: " + brute.Rear()); // 3
        brute.deQueue();
        brute.enQueue(4);
        System.out.println("Brute Force Rear after wrap: " + brute.Rear()); // 4

        System.out.println("---");

        // Testing Approach 2: Better (Two Pointers)
        MyCircularQueueBetter better = new MyCircularQueueBetter(3);
        better.enQueue(1);
        better.enQueue(2);
        better.enQueue(3);
        System.out.println("Better EnQueue 4 (Full): " + better.enQueue(4)); // false
        System.out.println("Better Rear: " + better.Rear()); // 3
        better.deQueue();
        better.enQueue(4);
        System.out.println("Better Rear after wrap: " + better.Rear()); // 4

        System.out.println("---");

        // Testing Approach 3: Optimized (Size Counter)
        MyCircularQueueOptimized optimized = new MyCircularQueueOptimized(3);
        optimized.enQueue(1);
        optimized.enQueue(2);
        optimized.enQueue(3);
        System.out.println("Optimized EnQueue 4 (Full): " + optimized.enQueue(4)); // false
        System.out.println("Optimized Rear: " + optimized.Rear()); // 3
        optimized.deQueue();
        optimized.enQueue(4);
        System.out.println("Optimized Rear after wrap: " + optimized.Rear()); // 4
    }
}
