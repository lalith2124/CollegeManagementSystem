public class Student extends Users{
    int rollNumber;
    String branch;
    float marks;
    Student(int id, String name,String email, int rollNumber, String branch, float marks) {
        super(id, name, email);
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.marks = marks;
    }
    void viewMarks(){
        System.out.println("Successfully viewed: " + marks);
    }

}
