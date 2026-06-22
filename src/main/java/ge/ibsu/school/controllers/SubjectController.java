package ge.ibsu.school.controllers;
import ge.ibsu.school.dto.AddSubjectRequest;
import ge.ibsu.school.entities.Subject;
import ge.ibsu.school.services.SubjectService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {
    private final SubjectService subjectService;
    public SubjectController(SubjectService subjectService) { this.subjectService = subjectService; }

    // GET /api/subjects/all
    @GetMapping("/all")
    public List<Subject> getAll() { return subjectService.getAll(); }

    // GET /api/subjects/{id}
    @GetMapping("/{id}")
    public Subject getById(@PathVariable Long id) { return subjectService.getById(id); }

    // POST /api/subjects/add  (TEACHER or ADMIN only)
    @PostMapping("/add")
    public Subject add(@RequestBody AddSubjectRequest req) { return subjectService.save(req); }

    // PUT /api/subjects/{id}
    @PutMapping("/{id}")
    public Subject update(@PathVariable Long id, @RequestBody AddSubjectRequest req) {
        return subjectService.update(id, req);
    }

    // GET /api/subjects/search?name=math
    @GetMapping("/search")
    public List<Subject> search(@RequestParam String name) { return subjectService.search(name); }

    // GET /api/subjects/by-teacher/{teacherId}
    @GetMapping("/by-teacher/{teacherId}")
    public List<Subject> getByTeacher(@PathVariable Long teacherId) {
        return subjectService.getByTeacher(teacherId);
    }
}
