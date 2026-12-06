package sn.isi.biblio.dao;

import sn.isi.biblio.model.Loan;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface LoanDao extends GenericDao<Loan, Integer> {
    Loan save(Connection cnx, Loan loan) throws SQLException;
    boolean markReturned(Connection cnx, int loanId, LocalDate returnDate, int penalty) throws SQLException;
    int countActiveLoansByStudentId(int studentId);
    int countOverdueLoansByStudentId(int studentId);
    List<Loan> findActiveLoans();
    List<String> findOverdueLoansWithDays();
    List<String> findTop5BorrowedBooks();
    List<String> findLoanCountByCategory();
    List<String> findTop5ActiveStudents();
    String getStockOccupancyRate();
}
