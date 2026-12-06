package sn.isi.biblio.dao;

import sn.isi.biblio.model.Loan;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class LoanDaoImpl implements LoanDao{
    @Override
    public Loan save(Connection cnx, Loan loan) throws SQLException {
        return null;
    }

    @Override
    public boolean markReturned(Connection cnx, int loanId, LocalDate returnDate, int penalty) throws SQLException {
        return false;
    }

    @Override
    public int countActiveLoansByStudentId(int studentId) {
        return 0;
    }

    @Override
    public int countOverdueLoansByStudentId(int studentId) {
        return 0;
    }

    @Override
    public List<Loan> findActiveLoans() {
        return List.of();
    }

    @Override
    public List<String> findOverdueLoansWithDays() {
        return List.of();
    }

    @Override
    public List<String> findTop5BorrowedBooks() {
        return List.of();
    }

    @Override
    public List<String> findLoanCountByCategory() {
        return List.of();
    }

    @Override
    public List<String> findTop5ActiveStudents() {
        return List.of();
    }

    @Override
    public String getStockOccupancyRate() {
        return "";
    }

    @Override
    public Loan save(Loan entity) {
        return null;
    }

    @Override
    public Optional<Loan> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean update(Loan entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
