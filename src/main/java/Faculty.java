public class Faculty extends Users {
    int empid;
    String subject;
    int salary;
    float result;

    Faculty(int id, String name, String email, int empid, String subject, int salary, float result) {
        super(id, name, email);
        this.empid = empid;
        this.subject = subject;
        this.salary = salary;
        this.result = result;
    }

    void upload() {
        System.out.println("Successfully uploaded marks: " + result);
    }
    void attendance(){
        System.out.println("Attendance took for this subject: " + subject);
    }
}