package ge.ibsu.school.controllers;
import ge.ibsu.school.dto.AddGradeRequest;
import ge.ibsu.school.dto.StudentAverageDto;
import ge.ibsu.school.dto.StudentGradeDto;
import ge.ibsu.school.entities.Grade;
import ge.ibsu.school.entities.User;
import ge.ibsu.school.services.GradeService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {
    private final GradeService gradeService;
    public GradeController(GradeService gradeService) { this.gradeService = gradeService; }

    // POST /api/grades/add — TEACHER adds a grade
    @PostMapping("/add")
    public Grade addGrade(@RequestBody AddGradeRequest req, Authentication auth) {
        User user = (User) auth.getPrincipal();
        return gradeService.addGrade(req, user.getId());
    }

    // PUT /api/grades/{id} — TEACHER edits their own grade
    @PutMapping("/{id}")
    public Grade updateGrade(@PathVariable Long id,
                             @RequestBody AddGradeRequest req, Authentication auth) {
        User user = (User) auth.getPrincipal();
        return gradeService.updateGrade(id, req, user.getId());
    }

    // GET /api/grades/student/{studentId} — all grades of a student
    @GetMapping("/student/{studentId}")
    public List<StudentGradeDto> getByStudent(@PathVariable Long studentId) {
        return gradeService.getGradesByStudent(studentId);
    }

    // GET /api/grades/my-grades — student sees their own grades
    @GetMapping("/my-grades")
    public List<StudentGradeDto> getMyGrades(Authentication auth) {
        User user = (User) auth.getPrincipal();
        ge.ibsu.school.entities.Student student = gradeService.getStudentByUserId(user.getId());
        return gradeService.getGradesByStudent(student.getId());
    }

    // GET /api/grades/subject/{subjectId} — all grades in a subject
    @GetMapping("/subject/{subjectId}")
    public List<StudentGradeDto> getBySubject(@PathVariable Long subjectId) {
        return gradeService.getGradesBySubject(subjectId);
    }

    // GET /api/grades/averages — average per student per subject
    @GetMapping("/averages")
    public List<StudentAverageDto> getAllAverages() { return gradeService.getAllAverages(); }

    // GET /api/grades/averages/student/{studentId}
    @GetMapping("/averages/student/{studentId}")
    public List<StudentAverageDto> getAveragesByStudent(@PathVariable Long studentId) {
        return gradeService.getAveragesByStudent(studentId);
    }

    // GET /api/grades/averages/my — student sees their own averages
    @GetMapping("/averages/my")
    public List<StudentAverageDto> getMyAverages(Authentication auth) {
        User user = (User) auth.getPrincipal();
        ge.ibsu.school.entities.Student student = gradeService.getStudentByUserId(user.getId());
        return gradeService.getAveragesByStudent(student.getId());
    }

    // GET /api/grades/subject/{subjectId}/average
    @GetMapping("/subject/{subjectId}/average")
    public Double getSubjectAverage(@PathVariable Long subjectId) {
        return gradeService.getSubjectAverage(subjectId);
    }

    // GET /api/grades/subject/{subjectId}/above-average
    @GetMapping("/subject/{subjectId}/above-average")
    public List<StudentGradeDto> getAboveAverage(@PathVariable Long subjectId) {
        return gradeService.getAboveAverageStudents(subjectId);
    }
}
