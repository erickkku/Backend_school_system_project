package ge.ibsu.school.repositories;
import ge.ibsu.school.dto.StudentAverageDto;
import ge.ibsu.school.dto.StudentGradeDto;
import ge.ibsu.school.entities.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {

    // All grades for a specific student
    @Query("SELECT new ge.ibsu.school.dto.StudentGradeDto(" +
           "CONCAT(g.student.user.firstName,' ',g.student.user.lastName)," +
           "g.subject.name, g.gradeValue, g.comment," +
           "CONCAT(g.teacher.user.firstName,' ',g.teacher.user.lastName)) " +
           "FROM Grade g WHERE g.student.id = :studentId " +
           "ORDER BY g.gradedAt DESC")
    List<StudentGradeDto> findGradesByStudent(@Param("studentId") Long studentId);

    // All grades for a specific subject
    @Query("SELECT new ge.ibsu.school.dto.StudentGradeDto(" +
           "CONCAT(g.student.user.firstName,' ',g.student.user.lastName)," +
           "g.subject.name, g.gradeValue, g.comment," +
           "CONCAT(g.teacher.user.firstName,' ',g.teacher.user.lastName)) " +
           "FROM Grade g WHERE g.subject.id = :subjectId " +
           "ORDER BY g.student.user.lastName ASC")
    List<StudentGradeDto> findGradesBySubject(@Param("subjectId") Long subjectId);

    // Average grade per student per subject
    @Query("SELECT new ge.ibsu.school.dto.StudentAverageDto(" +
           "CONCAT(g.student.user.firstName,' ',g.student.user.lastName)," +
           "g.subject.name, AVG(g.gradeValue)) " +
           "FROM Grade g " +
           "GROUP BY g.student.id, g.student.user.firstName, " +
           "g.student.user.lastName, g.subject.id, g.subject.name " +
           "ORDER BY g.student.user.lastName ASC")
    List<StudentAverageDto> findAverageGradesPerStudentPerSubject();

    // Average grade of specific student per subject
    @Query("SELECT new ge.ibsu.school.dto.StudentAverageDto(" +
           "CONCAT(g.student.user.firstName,' ',g.student.user.lastName)," +
           "g.subject.name, AVG(g.gradeValue)) " +
           "FROM Grade g WHERE g.student.id = :studentId " +
           "GROUP BY g.subject.id, g.subject.name, " +
           "g.student.user.firstName, g.student.user.lastName")
    List<StudentAverageDto> findAveragesByStudent(@Param("studentId") Long studentId);

    // Overall average for a subject
    @Query("SELECT AVG(g.gradeValue) FROM Grade g WHERE g.subject.id = :subjectId")
    Double findSubjectAverage(@Param("subjectId") Long subjectId);

    // Students above average in a subject (subquery)
    @Query("SELECT new ge.ibsu.school.dto.StudentGradeDto(" +
           "CONCAT(g.student.user.firstName,' ',g.student.user.lastName)," +
           "g.subject.name, g.gradeValue, g.comment," +
           "CONCAT(g.teacher.user.firstName,' ',g.teacher.user.lastName)) " +
           "FROM Grade g WHERE g.subject.id = :subjectId " +
           "AND g.gradeValue > (SELECT AVG(g2.gradeValue) FROM Grade g2 WHERE g2.subject.id = :subjectId)")
    List<StudentGradeDto> findAboveAverageStudents(@Param("subjectId") Long subjectId);

    // All grades given by a specific teacher
    List<Grade> findByTeacherId(Long teacherId);

    // Check if grade exists for student+subject
    boolean existsByStudentIdAndSubjectId(Long studentId, Long subjectId);
}
