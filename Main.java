import java.util.Scanner;



    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CircularQueue queue = new CircularQueue();

        int nextJobId = 101;
        int choice = 0;

        do {

            System.out.println("\n==============================");
            System.out.println(" PRINT JOB QUEUE MANAGEMENT");
            System.out.println("==============================");

            System.out.println("1. Add Print Job");
            System.out.println("2. Print Next Job");
            System.out.println("3. Display All Jobs");
            System.out.println("4. Queue Size");
            System.out.println("5. Check isEmpty");
            System.out.println("6. Check isFull");
            System.out.println("7. Display Circular Array");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Student name: ");
                        String student = input.nextLine().trim();

                        System.out.print("Document name: ");
                        String document = input.nextLine().trim();

                        System.out.print("Number of pages: ");
                        int pages = Integer.parseInt(
                                input.nextLine());

                        if (student.isEmpty()
                                || document.isEmpty()
                                || pages < 1) {

                            System.out.println("Invalid input!");
                            break;
                        }

                        String id = "J" + nextJobId++;

                        PrintJob job = new PrintJob(
                                id, student, document, pages);

                        queue.enqueue(job);

                        System.out.println("Job ID: " + id);

                        break;

                    case 2:

                        PrintJob printedJob = queue.dequeue();

                        if (printedJob != null) {

                            System.out.println(
                                    "Printing completed:");

                            printedJob.display();
                        }

                        break;

                    case 3:

                        queue.displayAll();

                        break;

                    case 4:

                        System.out.println("Queue Size: "
                                + queue.size());

                        break;

                    case 5:

                        System.out.println("isEmpty(): "
                                + queue.isEmpty());

                        break;

                    case 6:

                        System.out.println("isFull(): "
                                + queue.isFull());

                        break;

                    case 7:

                        queue.displayStorage();

                        break;

                    case 8:

                        System.out.println("Thank you!");

                        break;

                    default:

                        System.out.println("Invalid choice!");

                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

                choice = 0;
            }

        } while (choice != 8);

        input.close();
    }

