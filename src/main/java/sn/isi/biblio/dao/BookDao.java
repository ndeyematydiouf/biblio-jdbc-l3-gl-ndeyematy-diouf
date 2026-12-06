package sn.isi.biblio.dao;

import sn.isi.biblio.model.Book;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BookDao extends GenericDao<Book, Integer> {
    Optional<Book> findByIsbn(String isbn);
    List<Book> searchByTitle(String keyword);
    List<Book> searchByAuthorName(String keyword);
    List<Book> searchByCategoryLabel(String keyword);
    List<Book> findPage(int page, int pageSize);
    int countActiveLoansByBookId(int bookId);
    void decrementAvailableCopies(Connection cnx, int bookId) throws SQLException;
    void incrementAvailableCopies(Connection cnx, int bookId) throws SQLException;
}
