package persistence;

import domain.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student s);                      // insert ou update selon s.getId()
    Optional<Student> findById(Long id);
    Optional<Student> findByEmail(String email);
    List<Student> findAll();
    boolean deleteById(Long id);                  // true si supprimé
}
