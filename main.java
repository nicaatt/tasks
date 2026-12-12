
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private String surname;
    private int age;
    private int id;
    private String fatherName;

    public Student(String name, String surname, int age, int id, String fatherName) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.id = id;
        this.fatherName = fatherName;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public String getFatherName() {
        return fatherName;
    }
}

public class main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void addStudent() {
        System.out.print("Ad: ");
        String name = sc.nextLine();

        System.out.print("Soyad: ");
        String surname = sc.nextLine();

        System.out.print("Ata adi: ");
        String fatherName = sc.nextLine();

        System.out.print("Yas: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student student = new Student(name, surname, age, id, fatherName);
        students.add(student);

        System.out.println("Telebe elave edildi!");
    }

    public static void showStudents() {
        if (students.isEmpty()) {
            System.out.println("Siyahi bosdur.");
            return;
        }

        System.out.printf(
                "%-8s %-15s %-15s %-8s %-15s%n",
                "ID", "Ad", "Soyad", "Yas", "Ata adi"
        );

        System.out.println("--------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf(
                    "%-8d %-15s %-15s %-8d %-15s%n",
                    s.getId(),
                    s.getName(),
                    s.getSurname(),
                    s.getAge(),
                    s.getFatherName()
            );
        }
    }
    public static void findStudentById() {
        System.out.print("Telebenin ID-si: ");
        int searchId = Integer.parseInt(sc.nextLine());
        for (Student s : students) {
            if (s.getId() == searchId) {
                System.out.println("Telebe tapildi!");
                System.out.println("ID: " + s.getId());
                System.out.println("Ad: " + s.getName());
                System.out.println("Soyad: " + s.getSurname());
                System.out.println("Yas: " + s.getAge());
                System.out.println("Ata adi: " + s.getFatherName());
                return;
            }
        }
        System.out.println("Bu ID ile telebe tapilmadi.");
    }

    public static void task21() {

        int sum1 = 100 + 50;
        int sub1 = 100 - 50;
        int mul1 = 100 * 50;
        int div1 = 100 / 50;
        int rem1 = 100 % 50;

        String name = "Nicat";
        double kesr = 7.8;
        boolean isGood = true;
        int casted = (int) kesr; // burda netice 8 olur
        int rounded = (int) Math.round(kesr); // burda netice 7 olur

        byte b = (byte) 130;


        System.out.println(sum1 + " " + sub1 + " " + mul1 + " " + div1 + " " + rem1);
        System.out.println(name + " " + kesr + " " + isGood + " " + casted + " " + rounded);
        System.out.println(b);
    }

    public static void task31() {

        int seconds = 40000;
        int minutes = 40000/60;
        int hours = minutes/60;

        double celcius = 1.8;
        double fahrenheit = (celcius*(1.8) + 32);

        int thirdOne = 10 - 2 * 3 + 8 / 4 % 3;

        System.out.println(seconds + " " + minutes + " " + hours);
        System.out.println(celcius + " " + fahrenheit);
        System.out.println(thirdOne);

    }

    public static void extraTasksMenu() {
        while (true) {
            System.out.println("\n===== TASKLAR =====");
            System.out.println("2.1");
            System.out.println("3.1");
            System.out.println("0. Esas menyuy");
            System.out.print("Seciminiz: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "2.1":
                    task21();
                    break;

                case "3.1":
                    task31();
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Yanlis secim!");
            }
        }
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Telebe elave et");
            System.out.println("2. Telebeleri goster");
            System.out.println("3. ID ile telebe axtar");
            System.out.println("4. Elave tasklar");
            System.out.println("0. Proqramdan cix");
            System.out.print("Seciminiz: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;

                case "2":
                    showStudents();
                    break;
                case "3":
                    findStudentById();
                    break;
                case "4":
                    extraTasksMenu();
                    break;
                case "0":
                    System.out.println("Proqram bitdi.");
                    sc.close();
                    return;
                default:
                    System.out.println("Yanlis secim!");
            }
        }
    }
}
