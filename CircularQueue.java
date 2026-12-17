public class CircularQueue {
    private PrintJob[] data;
    private int front;
    private int count;

    // Constructor
    public CircularQueue() {
        data = new PrintJob[4];
        front = 0;
        count = 0;


    }

    // Queue size
    public int size() {
        return count;
    }

    // Check empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Check full
    public boolean isFull() {
        return count == data.length;
    }

    // Get rear index
    public int getRear() {
        if (isEmpty()) {
            return -1;
        }

        return (front + count - 1) % data.length;

    }

    // Expand capacity
    public void expandCapacity() {

        int oldCapacity = data.length;

        PrintJob[] bigger =
                new PrintJob[oldCapacity * 2];

        for (int i = 0; i < count; i++) {
            bigger[i] =
                    data[(front + i) % oldCapacity];
        }

        data = bigger;
        front = 0;

        System.out.println("Capacity expanded from "
                + oldCapacity + " to " + data.length);
    }

    // Enqueue
    public void enqueue(PrintJob job) {

        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + count) % data.length;

        data[rear] = job;
        count++;

        System.out.println("Job added successfully!");


    }

    // Dequeue
    public PrintJob dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        PrintJob job = data[front];

        data[front] = null;

        front = (front + 1) % data.length;

        count--;

        if (isEmpty()) {
            front = 0;
        }

        return job;
    }

    // Display all jobs
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No jobs waiting.");
            return;
        }

        System.out.printf("%-10s %-15s %-25s %-10s%n",
                "Job ID", "Student",
                "Document", "Pages");

        for (int i = 0; i < count; i++) {

            int index = (front + i) % data.length;

            data[index].display();
        }
    }
    // Display array storage
    public void displayStorage() {

        for (int i = 0; i < data.length; i++) {

            System.out.print("Index " + i + ": ");

            if (data[i] == null) {
                System.out.println("Empty");
            } else {
                System.out.println(data[i].getJobID());
            }
        }

        System.out.println("Front: "
                + (isEmpty() ? "-" : front));

        System.out.println("Rear: " + getRear());

        System.out.println("Size: " + size());

        System.out.println("Capacity: " + data.length);
    }
}








