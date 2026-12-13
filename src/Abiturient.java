import java.util.ArrayList;
import java.util.List;

public class Abiturient extends Person {
    private List<Exam> exams = new ArrayList<>();
    private boolean enrolled = false;
    private Faculty faculty;

    public Abiturient(String name) {
        super(name);
    }

    public List<Exam> getExams()  { return exams;    }
    public boolean isEnrolled()   { return enrolled; }
    public Faculty getFaculty()   { return faculty;  }


    public void setEnrolled(boolean enrolled) { this.enrolled = enrolled; }
    public void setFaculty(Faculty faculty)   { this.faculty = faculty;   }


    // доб экзамена
    public void addExam(Exam exam) {
        exams.add(exam);
    }


    // средний балл
    public double getAverageScore() {
        if (exams.isEmpty()) return 0;
        int sum = 0;
        for (Exam e : exams) {
            sum = sum + e.getGrade();
        }
        return (double) sum / exams.size();
    }


    // переопределения
    public String toString() {
        String fac = (faculty != null) ? faculty.getName() : "не выбран";
        String status = enrolled ? "ЗАЧИСЛЕН" : "не зачислен";
        return super.toString()
                + " | факультет: " + fac
                + " | средний балл: " + String.format("%.2f", getAverageScore())
                + " | " + status
                + " | экзамены: " + exams;
    }
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Abiturient a = (Abiturient) o;
        return exams.equals(a.exams);
    }
}