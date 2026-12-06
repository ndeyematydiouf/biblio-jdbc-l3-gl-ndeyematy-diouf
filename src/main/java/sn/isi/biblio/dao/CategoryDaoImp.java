package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CategoryDaoImp implements CategoryDao {


    @Override
    public Category save(Category entity) {
        return null;
    }

    @Override
    public Optional<Category> findById(Integer integer) {

        return Optional.empty();
    }


    @Override
    public boolean update(Category entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }

    @Override
    public Optional<Category> findByLabel(String label) {
        return Optional.empty();
    }

    @Override
    public int countBooksByCategoryId(int categoryId) {
        return 0;
    }

    @Override
    public List<String> findAllWithBookCount() {
        return List.of();
    }
}
