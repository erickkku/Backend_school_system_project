package ge.ibsu.school.controllers;
import ge.ibsu.school.entities.Student;
import ge.ibsu.school.services.StudentService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) { this.studentService = studentService; }

    // GET /api/students/all
    @GetMapping("/all")
    public List<Student> getAll() { return studentService.getAll(); }

    // GET /api/students/{id}
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) { return studentService.getById(id); }

    // GET /api/students/me — get MY student profile
    @GetMapping("/me")
    public Student getMyProfile(Authentication auth) {
        ge.ibsu.school.entities.User user = (ge.ibsu.school.entities.User) auth.getPrincipal();
        return studentService.getByUserId(user.getId());
    }
}
