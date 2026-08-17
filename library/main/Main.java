package library.main;

import library.model.Book;
import library.model.DigitalResource;
import library.model.LibraryResource;
import library.service.Printable;
import library.util.InputValidator;

public class Main {
    public static void main(String[] args) {
        // Step i & ii: Create at least 5 objects and store in an array
        LibraryResource[] resources = new LibraryResource[5];
        resources[0] = new Book(101, "Clean Code", "Robert C. Martin");
        resources[1] = new DigitalResource(102, "Introduction to Algorithms (PDF)", "Thomas H. Cormen");
        resources[2] = new Book(103, "Design Patterns", "Erich Gamma");
        resources[3] = new DigitalResource(104, "Java Concurrency in Practice (EPUB)", "Brian Goetz");
        resources[4] = new Book(105, "Effective Java", "Joshua Bloch");

        // Simulated overdue days for each resource
        int[] overdueDays = {4, 10, 0, 7, 2};

        System.out.println("========================================");
        System.out.println("   SMART LIBRARY MANAGEMENT SYSTEM      ");
        System.out.println("========================================\n");

        // Step iii: Display complete details
        System.out.println("--- RESOURCE DETAILS ---");
        for (LibraryResource resource : resources) {
            if (InputValidator.validateResourceId(resource.getResourceId())) {
                if (resource instanceof Printable) {
                    ((Printable) resource).printDetails();
                }
            } else {
                System.out.println("Invalid Resource ID for: " + resource.getTitle());
            }
        }

        // Step iv: Calculate total fine of all overdue resources
        double totalFine = 0.0;
        System.out.println("\n--- OVERDUE FINES BREAKDOWN ---");
        for (int i = 0; i < resources.length; i++) {
            int days = overdueDays[i];
            if (InputValidator.validateOverdueDays(days)) {
                double fine = resources[i].calculateFine(days);
                totalFine += fine;
                System.out.printf("[%s] Overdue: %d days | Fine: Rs. %.2f\n",
                        resources[i].getTitle(), days, fine);
            } else {
                System.out.println("Invalid overdue days entered for " + resources[i].getTitle());
            }
        }

        System.out.println("----------------------------------------");
        System.out.printf("Total Fine for All Resources: Rs. %.2f\n", totalFine);
        System.out.println("----------------------------------------\n");

        // Display total resources created using static method
        LibraryResource.displayTotalResources();
    }
}
