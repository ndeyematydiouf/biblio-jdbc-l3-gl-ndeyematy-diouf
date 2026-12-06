package sn.isi.biblio.dao;

import sn.isi.biblio.model.Book;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class BookDaoImpl implements BookDao{
    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return Optional.empty();
    }

    @Override
    public List<Book> searchByTitle(String keyword) {
        return List.of();
    }

    @Override
    public List<Book> searchByAuthorName(String keyword) {
        return List.of();
    }

    @Override
    public List<Book> searchByCategoryLabel(String keyword) {
        return List.of();
    }

    @Override
    public List<Book> findPage(int page, int pageSize) {
        return List.of();
    }

    @Override
    public int countActiveLoansByBookId(int bookId) {
        return 0;
    }

    @Override
    public void decrementAvailableCopies(Connection cnx, int bookId) throws SQLException {

    }

    @Override
    public void incrementAvailableCopies(Connection cnx, int bookId) throws SQLException {

    }

    @Override
    public Book save(Book entity) {
        return null;
    }

    @Override
    public Optional<Book> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean update(Book entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
