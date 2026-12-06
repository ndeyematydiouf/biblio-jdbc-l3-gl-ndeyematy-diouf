package sn.isi.biblio.model;

public class Book {
    private int id ;
    private String sibn;
    private String title;
    private int publicationYear;
    private String  publisher;
    private int pageCount;
    private int totalCopies;
    private int availableCopies;
    private Category category;
    private Author author ;

    public Book(int id, String sibn, String title, int publicationYear, String publisher, int pageCount, int totalCopies, int availableCopies, Category category, Author author) {
        this.id = id;
        this.sibn = sibn;
        this.title = title;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
        this.pageCount = pageCount;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.category = category;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSibn() {
        return sibn;
    }

    public void setSibn(String sibn) {
        this.sibn = sibn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", sibn='" + sibn + '\'' +
                ", title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", publisher='" + publisher + '\'' +
                ", pageCount=" + pageCount +
                ", totalCopies=" + totalCopies +
                ", availableCopies=" + availableCopies +
                ", category=" + category +
                ", author=" + author +
                '}';
    }
}
