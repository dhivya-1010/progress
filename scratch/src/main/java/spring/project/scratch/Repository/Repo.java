package spring.project.scratch.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.project.scratch.Entity.Student;

public interface Repo extends JpaRepository<Student,Integer> {
}
