package spring.project.scratch.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.project.scratch.Entity.Student;

import java.util.Optional;

public interface Repo extends JpaRepository<Student,Integer> {
    @Override
    Optional<Student> findById(Integer integer);
    Optional<Student> findByUsername(String username);

    @Override
    boolean existsById(Integer integer);

    boolean existsByUserName(String username);

    boolean existsByEmail(String email);
}
