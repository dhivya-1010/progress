package spring.project.scratch.Controller;

import org.springframework.web.bind.annotation.*;
import spring.project.scratch.Entity.Student;
import spring.project.scratch.Repository.Repo;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    @GetMapping("/student")
    public String getStudent(){
        return "success";
    }

    ArrayList<Student> list = new ArrayList<>();

    @PostMapping("/add")
    public String addStudent(@RequestBody Student s){
        list.add(s);
        return "student added";
    }

    @GetMapping("/list")
    public List<Student> listStudents(){
        return list;
    }


}
