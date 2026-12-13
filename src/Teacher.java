public class Teacher extends Person {
    private String department;

    public Teacher(String name, String department) {
        super(name);
        this.department = department;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    // выставление оценок
    public void setGrade(Exam exam, int grade) {
        if (grade < 0 || grade > 100) {
            System.out.println("Оценка должна быть от 0 до 100");
            return;
        }
        exam.setGrade(grade);
    }


    // переопределения
    public String toString() {
        return super.toString() + " (" + department + ")";
    }
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Teacher t = (Teacher) o;
        return department.equals(t.department);
    }
}