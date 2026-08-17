package library.model;

import library.service.Printable;

public class Book extends LibraryResource implements Printable {
    private static final double FINE_RATE_PER_DAY = 5.0;

    public Book(int resourceId, String title, String author) {
        super(resourceId, title, author);
    }

    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays * FINE_RATE_PER_DAY;
    }

    @Override
    public void printDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Type: Physical Book");
        System.out.println(getBaseDetails());
        System.out.println("Fine Rate: Rs. " + FINE_RATE_PER_DAY + "/day");
        System.out.println("----------------------------------------");
    }
}