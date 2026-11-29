package spring.project.scratch.Service;

import org.springframework.stereotype.Service;
import spring.project.scratch.Entity.Student;
import spring.project.scratch.Repository.Repo;

import java.util.List;

@Service
public class StudentService {
    private final Repo repo;

    public StudentService(Repo repo){
        this.repo = repo;
    }

    public String saveStudent(Student s){
        repo.save(s);
        return "student saved in repo";
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }
}
