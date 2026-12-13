public class Exam {
    private String subject;
    private int grade;
    private Teacher teacher;


    public Exam(String subject, Teacher teacher) {
        this.subject = subject;
        this.teacher = teacher;
        this.grade = 0;
    }


    public String getSubject() { return subject; }
    public int getGrade()      { return grade;   }
    public Teacher getTeacher(){ return teacher; }


    public void setSubject(String subject) { this.subject = subject; }
    public void setGrade(int grade)        { this.grade = grade;     }
    public void setTeacher(Teacher teacher){ this.teacher = teacher; }


    // переопределения
    public String toString() {
        return subject + ": " + grade + " (" + teacher.getName() + ")";
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Exam e = (Exam) o;
        return grade == e.grade
                && subject.equals(e.subject)
                && teacher.equals(e.teacher);
    }
}