package book;

public class Book {
    private int id;
    private String title;
    private String author;
    private String publisher;
    private int year;
    private int pages;
    private double price;

    // Конструктор повний
    public Book(int id, String title, String author, String publisher, int year, int pages, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
    }

    // Порожній конструктор
    public Book() { }

    // Геттери та сеттери
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // Метод для універсального встановлення значення за назвою поля
    public void setValue(String fieldName, Object value) {
        String f = fieldName.toLowerCase();
        switch (f) {
            case "id":
                if (value instanceof Number) this.id = ((Number) value).intValue();
                break;
            case "title":
                this.title = (String) value;
                break;
            case "author":
                this.author = (String) value;
                break;
            case "publisher":
                this.publisher = (String) value;
                break;
            case "year":
                if (value instanceof Number) this.year = ((Number) value).intValue();
                break;
            case "pages":
                if (value instanceof Number) this.pages = ((Number) value).intValue();
                break;
            case "price":
                if (value instanceof Number) this.price = ((Number) value).doubleValue();
                break;
            default:
                throw new IllegalArgumentException("Невідоме поле: " + fieldName);
        }
    }

    // Метод для універсального отримання значення за назвою поля
    public Object getValue(String fieldName) {
        String f = fieldName.toLowerCase();
        switch (f) {
            case "id": return id;
            case "title": return title;
            case "author": return author;
            case "publisher": return publisher;
            case "year": return year;
            case "pages": return pages;
            case "price": return price;
            default: throw new IllegalArgumentException("Невідоме поле: " + fieldName);
        }
    }

    @Override
    public String toString() {
        return String.format(
                "Book{id=%d, title='%s', author='%s', publisher='%s', year=%d, pages=%d, price=%.2f}",
                id, title, author, publisher, year, pages, price
        );
    }
}
