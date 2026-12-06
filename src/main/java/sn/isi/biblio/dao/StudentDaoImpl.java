package sn.isi.biblio.dao;

import sn.isi.biblio.model.Loan;
import sn.isi.biblio.model.Student;

import java.util.List;
import java.util.Optional;

public class StudentDaoImpl implements StudentDao{
    @Override
    public Optional<Student> findByStudentNumber(String studentNumber) {
        return Optional.empty();
    }

    @Override
    public List<Student> searchByLastName(String keyword) {
        return List.of();
    }

    @Override
    public List<Loan> findLoanHistoryByStudentId(int studentId) {
        return List.of();
    }

    @Override
    public Student save(Student entity) {
        return null;
    }

    @Override
    public Optional<Student> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean update(Student entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
