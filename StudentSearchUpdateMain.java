package oop.lab8;

public class StudentSearchUpdateMain {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        
        System.out.println("--- Step 1: Searching for Student ID 1 ---");
        dao.findStudentById(1);
        
        System.out.println("\n--- Step 2: Updating Mark for Student ID 1 to 95 ---");
        dao.updateStudentMark(1, 95);
        
        System.out.println("\n--- Step 3: Verifying the Update (Searching ID 1 Again) ---");
        dao.findStudentById(1);
    }
}
