import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // фаакультеты
        Faculty IT = new Faculty("АЙТИШНИК", 70);
        Faculty it = new Faculty("программист", 65);

        // преподаватели
        Teacher math = new Teacher("Иван Петров", "Математика");
        Teacher phys = new Teacher("Анна Сидорова", "Физика");

        // абитуриенты
        System.out.printf("введите ФИО абитуриента 1");
        Abiturient a1 = new Abiturient(scanner.nextLine());
        System.out.println("введите ФИО абитуриента 2");
        Abiturient a2 = new Abiturient(scanner.nextLine());
        System.out.printf("введите ФИО абитуриента 3");
        Abiturient a3 = new Abiturient(scanner.nextLine());

        // регистрация на факультеты
        IT.register(a1);
        IT.register(a2);
        it.register(a3);

        int minGrade = 50;
        int maxGrade = 100;

        // экзамены и оценки
        Exam e1 = new Exam("Математика", math);
        math.setGrade(e1, minGrade + random.nextInt(maxGrade - minGrade + 1));
        a1.addExam(e1);

        Exam e2 = new Exam("Физика", phys);
        phys.setGrade(e2, minGrade + random.nextInt(maxGrade - minGrade + 1));
        a1.addExam(e2);

        Exam e3 = new Exam("Математика", math);
        math.setGrade(e3, minGrade + random.nextInt(maxGrade - minGrade + 1));
        a2.addExam(e3);

        Exam e4 = new Exam("Физика", math);
        math.setGrade(e4, minGrade + random.nextInt(maxGrade - minGrade + 1));
        a2.addExam(e4);

        Exam e5 = new Exam("Математика", phys);
        phys.setGrade(e2, minGrade + random.nextInt(maxGrade - minGrade + 1));
        a3.addExam(e2);

        Exam e6 = new Exam("Физика", phys);
        phys.setGrade(e2, minGrade + random.nextInt(maxGrade - minGrade + 1));
        a3.addExam(e2);

        // система
        AdmissionSystem system = new AdmissionSystem();
        system.addAbiturient(a1);
        system.addAbiturient(a2);
        system.addAbiturient(a3);

        // отчёт
        system.enroll(IT);
        system.enroll(it);
        system.printReport();

        System.out.println("\n=== Зачислены на " + IT.getName() + " ===");
        for (Abiturient a : IT.getApplicants()) {
            if (a.isEnrolled()) System.out.println(a);
        }

        System.out.println("\n=== Зачислены на " + it.getName() + " ===");
        for (Abiturient a : it.getApplicants()) {
            if (a.isEnrolled()) System.out.println(a);
        }
    }
}