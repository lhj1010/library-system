package entity;

public class Book {
    private int id;
    private String isbn;
    private String name;
    private String author;
    private String publisher;
    private String location;
    private int count;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
}
