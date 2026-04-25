package lms;

public class Book extends LibraryEntity {

    private String  author;
    private boolean isAvailable;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author      = author;
        this.isAvailable = true;
    }

    public String  getAuthor()   { return author; }
    public boolean isAvailable() { return isAvailable; }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    @Override
    public String getInfo() {
        return String.format(
            "  [BOOK]   ID: %-6s | Title: %-30s | Author: %-20s | Status: %s",
            getId(), getName(), author,
            isAvailable ? "Available" : "Borrowed"
        );
    }

    public String toCsv() {
        return getId() + "," + getName() + "," + author + "," + isAvailable;
    }

    public static Book fromCsv(String csvLine) {
        String[] parts = csvLine.split(",", -1);
        if (parts.length < 4) {
            throw new IllegalArgumentException("Invalid book CSV: " + csvLine);
        }
        Book book = new Book(parts[0].trim(), parts[1].trim(), parts[2].trim());
        book.setAvailable(Boolean.parseBoolean(parts[3].trim()));
        return book;
    }
}