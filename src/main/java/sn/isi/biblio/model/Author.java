package sn.isi.biblio.model;

public class Author {
     private int id;
     private String firstName ;
    private String nationality;

    public Author(int id, String firstName, String nationality) {
        this.id = id;
        this.firstName = firstName;
        this.nationality = nationality;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}
