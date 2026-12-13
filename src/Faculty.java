import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private int passingScore;
    private List<Abiturient> applicants = new ArrayList<>();

    public Faculty(String name, int passingScore) {
        this.name = name;
        this.passingScore = passingScore;
    }

    public String getName()      { return name;         }
    public int getPassingScore() { return passingScore; }
    public List<Abiturient> getApplicants() { return applicants; }

    public void setName(String name)              { this.name = name;               }
    public void setPassingScore(int passingScore) { this.passingScore = passingScore; }


    // регистрация абитуриента на фукультет
    public void register(Abiturient abiturient) {
        abiturient.setFaculty(this);
        applicants.add(abiturient);
    }


    public String toString() {
        return "Факультет " + name + " (проходной балл: " + passingScore + ")";
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Faculty f = (Faculty) o;
        return passingScore == f.passingScore && name.equals(f.name);
    }
}