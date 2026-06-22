package ge.ibsu.school.services;
import ge.ibsu.school.dto.AddSubjectRequest;
import ge.ibsu.school.entities.Subject;
import ge.ibsu.school.entities.Teacher;
import ge.ibsu.school.repositories.SubjectRepository;
import ge.ibsu.school.repositories.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectService {
    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;

    public SubjectService(SubjectRepository subjectRepository, TeacherRepository teacherRepository) {
        this.subjectRepository = subjectRepository;
        this.teacherRepository = teacherRepository;
    }

    public List<Subject> getAll() { return subjectRepository.findAll(); }

    public Subject getById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("SUBJECT_NOT_FOUND"));
    }

    public Subject save(AddSubjectRequest req) {
        if (req.getName() == null || req.getName().isBlank())
            throw new IllegalArgumentException("SUBJECT_NAME_REQUIRED");
        Subject subject = new Subject();
        subject.setName(req.getName());
        subject.setDescription(req.getDescription());
        if (req.getTeacherId() != null) {
            Teacher teacher = teacherRepository.findById(req.getTeacherId())
                    .orElseThrow(() -> new IllegalArgumentException("TEACHER_NOT_FOUND"));
            subject.setTeacher(teacher);
        }
        return subjectRepository.save(subject);
    }

    public List<Subject> getByTeacher(Long teacherId) {
        return subjectRepository.findByTeacherId(teacherId);
    }

    public List<Subject> search(String name) {
        return subjectRepository.searchByName(name);
    }

    public Subject update(Long id, AddSubjectRequest req) {
        Subject subject = getById(id);
        if (req.getName() != null && !req.getName().isBlank()) subject.setName(req.getName());
        if (req.getDescription() != null) subject.setDescription(req.getDescription());
        if (req.getTeacherId() != null) {
            Teacher teacher = teacherRepository.findById(req.getTeacherId())
                    .orElseThrow(() -> new IllegalArgumentException("TEACHER_NOT_FOUND"));
            subject.setTeacher(teacher);
        }
        return subjectRepository.save(subject);
    }
}
