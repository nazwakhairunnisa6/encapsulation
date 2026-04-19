
    import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Input Mahasiswa ---");
        System.out.print("Nama: ");
        String sName = scanner.nextLine();
        System.out.print("Alamat: ");
        String sAddress = scanner.nextLine();
        
        Student s1 = new Student(sName, sAddress);
        s1.addCourseGrade("Java", 90);
        
        System.out.println(s1.toString());
        s1.printGrades();

        System.out.println("\n--- Input Dosen ---");
        System.out.print("Nama Dosen: ");
        String tName = scanner.nextLine();
        Teacher t1 = new Teacher(tName, "Kampus");
        t1.addCourse("PBO");
        
        System.out.println(t1.toString());
        
        scanner.close();
    }
}

