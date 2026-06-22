package ge.ibsu.school.dto;

public class StudentAverageDto {
    private String studentName;
    private String subjectName;
    private Double averageGrade;

    public StudentAverageDto(String studentName, String subjectName, Double averageGrade) {
        this.studentName = studentName;
        this.subjectName = subjectName;
        this.averageGrade = averageGrade;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public Double getAverageGrade() {
        return averageGrade;
    }
}
