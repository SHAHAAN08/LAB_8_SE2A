public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Ali";
        s1.age = 20;
        s1.rollNo = 101;
        s1.semester = 3;

        s1.displayPerson();

        System.out.println("Roll No: " + s1.rollNo);
        System.out.println("Semester: " + s1.semester);
    }
}