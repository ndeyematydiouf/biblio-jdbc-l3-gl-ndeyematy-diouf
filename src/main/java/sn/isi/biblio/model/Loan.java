package sn.isi.biblio.model;

import java.time.LocalDate;

public class Loan {
    private int id;
    private Student student;
    private Book book ;
    private LocalDate dueDate;
    private LocalDate returndate;
    private int penalty;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getReturndate() {
        return returndate;
    }

    public void setReturndate(LocalDate returndate) {
        this.returndate = returndate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public int getPenalty() {
        return penalty;
    }

    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }

    public Loan(int id, Student student, Book book, LocalDate dueDate, LocalDate returndate, int penalty) {
        this.id = id;
        this.student = student;
        this.book = book;
        this.dueDate = dueDate;
        this.returndate = returndate;
        this.penalty = penalty;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", student=" + student +
                ", book=" + book +
                ", dueDate=" + dueDate +
                ", returndate=" + returndate +
                ", penalty=" + penalty +
                '}';
    }
}
