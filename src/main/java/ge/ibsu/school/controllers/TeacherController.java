package ge.ibsu.school.controllers;
import ge.ibsu.school.entities.Teacher;
import ge.ibsu.school.services.TeacherService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {
    private final TeacherService teacherService;
    public TeacherController(TeacherService teacherService) { this.teacherService = teacherService; }

    // GET /api/teachers/all
    @GetMapping("/all")
    public List<Teacher> getAll() { return teacherService.getAll(); }

    // GET /api/teachers/{id}
    @GetMapping("/{id}")
    public Teacher getById(@PathVariable Long id) { return teacherService.getById(id); }

    // GET /api/teachers/me — get MY teacher profile
    @GetMapping("/me")
    public Teacher getMyProfile(Authentication auth) {
        ge.ibsu.school.entities.User user = (ge.ibsu.school.entities.User) auth.getPrincipal();
        return teacherService.getByUserId(user.getId());
    }
}
