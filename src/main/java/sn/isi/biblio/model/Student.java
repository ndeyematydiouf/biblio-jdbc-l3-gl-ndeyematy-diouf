package sn.isi.biblio.model;

public class Student {
    private int id;
    private String studentNumber;
    private String lastName ;
    private String firstName;
    private String email;
    private String program;
    private String lavel;

    public Student(int id, String lastName, String studentNumber, String firstName, String email, String program, String lavel) {
        this.id = id;
        this.lastName = lastName;
        this.studentNumber = studentNumber;
        this.firstName = firstName;
        this.email = email;
        this.program = program;
        this.lavel = lavel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public String getLavel() {
        return lavel;
    }

    public void setLavel(String lavel) {
        this.lavel = lavel;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", studentNumber='" + studentNumber + '\'' +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", email='" + email + '\'' +
                ", program='" + program + '\'' +
                ", lavel='" + lavel + '\'' +
                '}';
    }
}
