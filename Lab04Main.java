public class Lab04Main {
    public static void main(String[] args) {

        StaffMember.showSystemName();
        UniversityPolicy.showPolicyHeader();
        System.out.println(UniversityPolicy.UNIVERSITY_NAME);

        Lecturer l1 = new Lecturer("Kamal", "L001", "IT", 3, 50000);
        Lecturer l2 = new Lecturer("Mahinda", "L002", "CS", 2, 60000);
        LabAssistant la1 = new LabAssistant("Ranil", "A001", "IT", 120, 500);

        l1.changeDepartment("Software Engineering");

        l1.displayLecturerDetails();
        double p1 = l1.calculateMonthlyPayment();
        System.out.println("Payment: " + p1);

        l2.displayLecturerDetails();
        double p2 = l2.calculateMonthlyPayment();
        System.out.println("Payment: " + p2);

        la1.displayLabAssistantDetails();
        double p3 = la1.calculateMonthlyPayment();
        System.out.println("Payment: " + p3);

        double total = p1 + p2 + p3;
        System.out.println("Total Payment: " + total);

        System.out.println("Staff Count: " + StaffMember.getStaffCount());

        l1.showCommonNotice();
        l2.showCommonNotice();
        la1.showCommonNotice();
    }
}