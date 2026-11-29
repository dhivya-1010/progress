package spring.project.scratch.Controller;

import org.springframework.web.bind.annotation.*;
import spring.project.scratch.Entity.Student;
import spring.project.scratch.Service.StudentService;
import spring.project.scratch.Repository.Repo;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    public final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/student")
    public String getStudent(){
        return "success";
    }

    ArrayList<Student> list = new ArrayList<>();

    @PostMapping("/add")
    public String addStudent(@RequestBody Student s){
        studentService.saveStudent(s);
        return "student added";
    }

    @GetMapping("/list")
    public List<Student> listStudents(){
        //return list;
        return studentService.getAllStudents();
    }


}
