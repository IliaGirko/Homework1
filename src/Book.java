public class Book {
    private final String bookName;
    private final Author author;
    private int yearOfPublication;

    public Book (String bookName, Author author, int yearOfPublication){
        this.bookName = bookName;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
    }

    public void setYearOfPublication(int yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }

    public String getBookName() {
        return this.bookName;
    }

    public String getAuthor() {
        return this.author.getFullName();
    }

    public int getYearOfPublication() {
        return this.yearOfPublication;
    }
}
