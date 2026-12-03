public class Maintsk7 {
    public static void main(String[] args) {

        SportsStudent s1 = new SportsStudent();

        s1.name = "Ahmed";
        s1.age = 21;
        s1.rollNo = 102;
        s1.semester = 4;
        s1.sportName = "Cricket";

        s1.displayPerson();

        System.out.println("Roll No: " + s1.rollNo);
        System.out.println("Semester: " + s1.semester);

        s1.displaySport();
    }
}