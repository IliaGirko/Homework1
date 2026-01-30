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
}
