package library.model;

public abstract class LibraryResource {
    private int resourceId;
    private String title;
    private String author;

    private static String libraryName = "Central University Library";
    private static int totalResources = 0;

    public LibraryResource(int resourceId, String title, String author) {
        this.resourceId = resourceId;
        this.title = title;
        this.author = author;
        totalResources++;
    }

    public abstract double calculateFine(int overdueDays);

    // Getters and Setters
    public int getResourceId() {
        return resourceId;
    }

    public void setResourceId(int resourceId) {
        this.resourceId = resourceId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public static String getLibraryName() {
        return libraryName;
    }

    public static void setLibraryName(String name) {
        libraryName = name;
    }

    public static int getTotalResources() {
        return totalResources;
    }

    public static void displayTotalResources() {
        System.out.println("Total Library Resources Created: " + totalResources);
    }

    // Protected helper to format common details
    protected String getBaseDetails() {
        return "Library: " + libraryName +
                "\nResource ID: " + resourceId +
                "\nTitle: " + title +
                "\nAuthor: " + author;
    }
}
