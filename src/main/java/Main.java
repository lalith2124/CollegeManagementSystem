public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(409,"LALITH","laith@example",19028,"ECE",76.9f);
        s1.login();
        s1.viewMarks();
        s1.viewProfile();
        s1.logout();

        System.out.println("------------------------------------------------------");

        Faculty f1 = new Faculty(420,"Master","master@example",432,"JAVA",45000,76.9F);
        f1.login();
        f1.viewProfile();
        f1.upload();
        f1.attendance();
        f1.logout();
    }
}
