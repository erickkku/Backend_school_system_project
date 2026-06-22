package ge.ibsu.school.services;
import ge.ibsu.school.dto.AddGradeRequest;
import ge.ibsu.school.dto.StudentAverageDto;
import ge.ibsu.school.dto.StudentGradeDto;
import ge.ibsu.school.entities.*;
import ge.ibsu.school.repositories.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GradeService {
    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;

    public GradeService(GradeRepository gradeRepository, StudentRepository studentRepository,
                        SubjectRepository subjectRepository, TeacherRepository teacherRepository) {
        this.gradeRepository = gradeRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.teacherRepository = teacherRepository;
    }

    @Transactional
    public Grade addGrade(AddGradeRequest req, Long teacherUserId) {
        if (req.getGradeValue() == null) throw new IllegalArgumentException("GRADE_VALUE_REQUIRED");
        if (req.getGradeValue() < 0 || req.getGradeValue() > 10)
            throw new IllegalArgumentException("GRADE_MUST_BE_BETWEEN_0_AND_10");
        Student student = studentRepository.findById(req.getStudentId())
                .orElseThrow(() -> new IllegalArgumentException("STUDENT_NOT_FOUND"));
        Subject subject = subjectRepository.findById(req.getSubjectId())
                .orElseThrow(() -> new IllegalArgumentException("SUBJECT_NOT_FOUND"));
        Teacher teacher = teacherRepository.findByUserId(teacherUserId)
                .orElseThrow(() -> new IllegalArgumentException("TEACHER_NOT_FOUND"));
        Grade grade = new Grade();
        grade.setStudent(student);
        grade.setSubject(subject);
        grade.setTeacher(teacher);
        grade.setGradeValue(req.getGradeValue());
        grade.setComment(req.getComment());
        return gradeRepository.save(grade);
    }

    @Transactional
    public Grade updateGrade(Long gradeId, AddGradeRequest req, Long teacherUserId) {
        Grade grade = gradeRepository.findById(gradeId)
                .orElseThrow(() -> new IllegalArgumentException("GRADE_NOT_FOUND"));
        Teacher teacher = teacherRepository.findByUserId(teacherUserId)
                .orElseThrow(() -> new IllegalArgumentException("TEACHER_NOT_FOUND"));
        if (!grade.getTeacher().getId().equals(teacher.getId()))
            throw new IllegalArgumentException("NOT_YOUR_GRADE_TO_EDIT");
        if (req.getGradeValue() != null) {
            if (req.getGradeValue() < 0 || req.getGradeValue() > 10)
                throw new IllegalArgumentException("GRADE_MUST_BE_BETWEEN_0_AND_10");
            grade.setGradeValue(req.getGradeValue());
        }
        if (req.getComment() != null) grade.setComment(req.getComment());
        return gradeRepository.save(grade);
    }

    public List<StudentGradeDto> getGradesByStudent(Long studentId) {
        return gradeRepository.findGradesByStudent(studentId);
    }
    public List<StudentGradeDto> getGradesBySubject(Long subjectId) {
        return gradeRepository.findGradesBySubject(subjectId);
    }
    public List<StudentAverageDto> getAllAverages() {
        return gradeRepository.findAverageGradesPerStudentPerSubject();
    }
    public List<StudentAverageDto> getAveragesByStudent(Long studentId) {
        return gradeRepository.findAveragesByStudent(studentId);
    }
    public Double getSubjectAverage(Long subjectId) {
        return gradeRepository.findSubjectAverage(subjectId);
    }
    public List<StudentGradeDto> getAboveAverageStudents(Long subjectId) {
        return gradeRepository.findAboveAverageStudents(subjectId);
    }
    public Student getStudentByUserId(Long userId) {
        return studentRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("STUDENT_PROFILE_NOT_FOUND"));
    }
}
