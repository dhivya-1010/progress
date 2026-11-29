package spring.project.scratch.Service;

import org.springframework.stereotype.Service;
import spring.project.scratch.Repository.Repo;

@Service
public class StudentService {
    private final Repo repo;

    public StudentService(Repo repo){
        this.repo = repo;
    }
}
