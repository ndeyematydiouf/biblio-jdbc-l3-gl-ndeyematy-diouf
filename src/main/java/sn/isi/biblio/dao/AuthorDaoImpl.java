package sn.isi.biblio.dao;

import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Book;

import java.util.List;
import java.util.Optional;

public class AuthorDaoImpl implements AuthorDao{
    @Override
    public List<Author> searchByLastName(String keyword) {
        return List.of();
    }

    @Override
    public List<Book> findBooksByAuthorId(int authorId) {
        return List.of();
    }

    @Override
    public Author save(Author entity) {
        return null;
    }

    @Override
    public Optional<Author> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean update(Author entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
