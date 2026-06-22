package ge.ibsu.school.dto;

public class StudentGradeDto {
    private String studentName;
    private String subjectName;
    private Double gradeValue;
    private String comment;
    private String teacherName;

    public StudentGradeDto(String studentName, String subjectName,
                           Double gradeValue, String comment, String teacherName) {
        this.studentName = studentName;
        this.subjectName = subjectName;
        this.gradeValue = gradeValue;
        this.comment = comment;
        this.teacherName = teacherName;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public Double getGradeValue() {
        return gradeValue;
    }

    public String getComment() {
        return comment;
    }

    public String getTeacherName() {
        return teacherName;
    }
}
