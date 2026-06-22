package ge.ibsu.school.services;
import ge.ibsu.school.entities.Teacher;
import ge.ibsu.school.repositories.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    public TeacherService(TeacherRepository teacherRepository) { this.teacherRepository = teacherRepository; }
    public List<Teacher> getAll() { return teacherRepository.findAll(); }
    public Teacher getById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("TEACHER_NOT_FOUND"));
    }
    public Teacher getByUserId(Long userId) {
        return teacherRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("TEACHER_PROFILE_NOT_FOUND"));
    }
}
