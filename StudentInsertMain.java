package oop.lab8;

public class StudentInsertMain {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        
        Student student1 = new Student(1, "Nimal Perera", 82);
        Student student2 = new Student(2, "Anura Silva", 75);
        Student student3 = new Student(3, "Fathima Rizan", 88);
        Student student4 = new Student(4, "John Doe", 64);
        
        System.out.println("--- Starting Insertion ---");
        
        dao.addStudent(student1);
        dao.addStudent(student2);
        dao.addStudent(student3);
        dao.addStudent(student4);
        
        System.out.println("--- All Students Saved Successfully ---");
    }
}