package ge.ibsu.school.services;
import ge.ibsu.school.entities.Student;
import ge.ibsu.school.repositories.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) { this.studentRepository = studentRepository; }
    public List<Student> getAll() { return studentRepository.findAll(); }
    public Student getById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("STUDENT_NOT_FOUND"));
    }
    public Student getByUserId(Long userId) {
        return studentRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("STUDENT_PROFILE_NOT_FOUND"));
    }
}
