public class Teacher extends Person {
    String subject;

    void displayTeacher() {
        displayPerson();
        System.out.println("Subject: " + subject);
    }
}