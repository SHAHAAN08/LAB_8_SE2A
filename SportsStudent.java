public class SportsStudent extends Student implements Athlete {

    String sportName;

    public void displaySport() {
        System.out.println("Sport: " + sportName);
    }
}