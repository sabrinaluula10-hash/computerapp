
public class computerapp {
}class PrintJob {
    String jobID;
    String studentName;
    String documentName;
    int pages;

    PrintJob(String jobID, String studentName,
             String documentName, int pages) {
        this.jobID = jobID;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    void display() {
        System.out.println(jobID + " | " + studentName
                + " | " + documentName + " | "
                + pages + " Pages");
    }
}

class CircularQueue {

    private PrintJob[] jobs;
    private int front;
    private int count;
    private int capacity;
    private int nextID = 101;


    CircularQueue() {
        capacity = 4;
        jobs = new PrintJob[capacity];
        front = 0;
        count = 0;
    }


    public int size() {
        return count;
    }


    public boolean isEmpty() {
        return count == 0;
    }

    // Check if queue is full
    public boolean isFull() {
        return count == capacity;
    }

    // Double the capacity
    public void expandCapacity() {

        int newCapacity = capacity * 2;
        PrintJob[] newJobs = new PrintJob[newCapacity];

        // Copy elements in FIFO order
        for (int i = 0; i < count; i++) {
            newJobs[i] = jobs[(front + i) % capacity];
        }

        jobs = newJobs;
        capacity = newCapacity;
        front = 0;
    }

    // Add a new print job
    public void enqueue(String student, String document, int pages) {

        if (student == null || student.trim().isEmpty()
                || document == null || document.trim().isEmpty()
                || pages <= 0) {

            System.out.println("Invalid input!");
            return;
        }

        // Expand first if full
        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + count) % capacity;

        String id = "J" + nextID;
        nextID++;

        jobs[rear] = new PrintJob(id, student, document, pages);
        count++;

        System.out.println(id + " added successfully.");
    }

    // Remove the oldest print job
    public void dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty. No job to print.");
            return;
        }

        System.out.print("Printing job: ");
        jobs[front].display();

        jobs[front] = null;
        front = (front + 1) % capacity;
        count--;
    }

    // Display all jobs in FIFO order
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No waiting print jobs.");
            return;
        }

        System.out.println("\nWaiting Print Jobs:");

        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            jobs[index].display();
        }
    }

    // Display queue information
    public void showStatus() {

        int rear = count == 0 ? -1 :
                (front + count - 1) % capacity;

        System.out.println("Size: " + size());
        System.out.println("Capacity: " + capacity);
        System.out.println("Front: " + front);
        System.out.println("Rear: " + rear);
        System.out.println("Empty: " + isEmpty());
        System.out.println("Full: " + isFull());
    }
}
public static void main() {

} void main(String[] args) {

    CircularQueue queue =new CircularQueue();;
    System.out.println("PRINT JOB QUEUE MANAGEMENT");

    // STEP 1: Check empty queue
    System.out.println("\nSTEP 1: Empty Queue");

    queue.showStatus();
    queue.dequeue();

    // STEP 2: Enqueue J101 to J104
    System.out.println("\nSTEP 2: Enqueue J101-J104");

    queue.enqueue("Warsame", "Assignment.docx", 5);
    queue.enqueue("Amina", "Report.pdf", 3);
    queue.enqueue("Ahmed", "Project.docx", 10);
    queue.enqueue("Fatima", "Notes.pdf", 4);

    queue.showStatus();

    // STEP 3: Dequeue twice
    System.out.println("\nSTEP 3: Dequeue Twice");

    queue.dequeue();
    queue.dequeue();

    queue.showStatus();

    // STEP 4: Enqueue J105 and J106
    System.out.println("\nSTEP 4: Enqueue J105 and J106");

    queue.enqueue("Hassan", "Homework.pdf", 6);
    queue.enqueue("Maryan", "Research.docx", 8);

    queue.showStatus();

    // STEP 5: Enqueue J107
    System.out.println("\nSTEP 5: Enqueue J107");

    queue.enqueue("Ali", "FinalProject.pdf", 12);

    queue.showStatus();
    queue.displayAll();

    // STEP 6: Display and dequeue all
    System.out.println("\nSTEP 6: Display and Dequeue All");

    queue.displayAll();

    while (!queue.isEmpty()) {
        queue.dequeue();
    }

    queue.showStatus();

    // STEP 7: Test expansion separately
    System.out.println("\nSTEP 7: Expand Capacity Separately");

    queue.enqueue("Omar", "Java.pdf", 4);
    queue.enqueue("Hodan", "Database.docx", 6);

    System.out.println("\nBefore Expansion:");
    queue.showStatus();
    queue.displayAll();

    queue.expandCapacity();

    System.out.println("\nAfter Expansion:");
    queue.showStatus();
    queue.displayAll();


}





