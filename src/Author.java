import java.util.Objects;

public class Author {
    private String firstNameAuthorBook;
    private String secondNameAuthorBook;

    public Author(String firstName, String secondName) {
        this.firstNameAuthorBook = firstName;
        this.secondNameAuthorBook = secondName;
    }

    public void setFirstNameAuthorBook(String firstNameAuthorBook) {
        this.firstNameAuthorBook = firstNameAuthorBook;
    }

    public void setSecondNameAuthorBook(String secondNameAuthorBook) {
        this.secondNameAuthorBook = secondNameAuthorBook;
    }

    public String getFirstNameAuthorBook() {
        return this.firstNameAuthorBook;
    }

    public String getSecondNameAuthorBook() {
        return this.secondNameAuthorBook;
    }

    public String getFullName() {
        return this.firstNameAuthorBook + " " + this.secondNameAuthorBook;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Author author = (Author) o;
        return Objects.equals(firstNameAuthorBook, author.firstNameAuthorBook);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(firstNameAuthorBook);
    }

    @Override
    public String toString() {
        return "Author{" +
                "firstNameAuthorBook='" + firstNameAuthorBook + '\'' +
                ", secondNameAuthorBook='" + secondNameAuthorBook + '\'' +
                '}';
    }
}
