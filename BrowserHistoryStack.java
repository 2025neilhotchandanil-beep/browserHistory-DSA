import java.util.Scanner;

public class BrowserHistoryStack {
    static final int MAX_SIZE = 100;
    static String[] stack = new String[MAX_SIZE];
    static int top = -1;

    // Push operation
    static void push(String url) {
        if (top == MAX_SIZE - 1) {
            System.out.println("Stack Overflow! Cannot add more pages.");
        } else {
            stack[++top] = url;
            System.out.println("Visited: " + url);
        }
    }

    // Pop operation
    static void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow! No page to go back to.");
        } else {
            System.out.println("Going back from: " + stack[top]);
            stack[top--] = null;

            if (top >= 0) {
                System.out.println("Current page: " + stack[top]);
            } else {
                System.out.println("No previous page available.");
            }
        }
    }

    // Peek operation
    static void peek() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Current page: " + stack[top]);
        }
    }

    // Display operation
    static void display() {
        if (top == -1) {
            System.out.println("Browser history is empty.");
        } else {
            System.out.println("\nBrowser History:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Browser History Stack ---");
            System.out.println("1. Push (Visit New Page)");
            System.out.println("2. Pop (Back)");
            System.out.println("3. Peek (Current Page)");
            System.out.println("4. Display History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter URL: ");
                    String url = sc.nextLine();
                    push(url);
                    break;

                case 2:
                    pop();
                    break;

                case 3:
                    peek();
                    break;

                case 4:
                    display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}