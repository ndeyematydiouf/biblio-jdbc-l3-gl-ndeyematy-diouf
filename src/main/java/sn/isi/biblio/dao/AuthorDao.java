package sn.isi.biblio.dao;

import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Book;

import java.util.List;

public interface AuthorDao extends GenericDao<Author, Integer> {
    List<Author> searchByLastName(String keyword);
    List<Book> findBooksByAuthorId(int authorId);
}
