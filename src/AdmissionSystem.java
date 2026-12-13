import java.util.ArrayList;
import java.util.List;

public class AdmissionSystem {
    private List<Abiturient> allAbiturients = new ArrayList<>();

    // добовление абитуриента в базу
    public void addAbiturient(Abiturient a) {
        allAbiturients.add(a);
    }

    // зачисление на факультет
    public List<Abiturient> enroll(Faculty faculty) {
        List<Abiturient> result = new ArrayList<>();
        for (Abiturient a : faculty.getApplicants()) {
            if (a.getAverageScore() >= faculty.getPassingScore()) {
                a.setEnrolled(true);
                result.add(a);
            }
        }
        return result;
    }

    // отчёт
    public void printReport() {
        System.out.println("=== Абитуриенты и их средние баллы ===");
        for (Abiturient a : allAbiturients) {
            System.out.println(a);
        }
    }
}