import java.util.HashMap;
import java.util.List;

public class SportsEvent {
    private HashMap<Integer, Athlete> athletes;
    private String name;

    public SportsEvent(String name) {
        athletes = new HashMap<>();
        this.setName(name);
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }


    public int getParticipantCount() {
        return -1;
    }

    public void addAthlete(Athlete athlete) {

    }

    public List<Athlete> getTopAthletes(int i) {
        return null;
    }

    public Athlete getAthleteByRaceNumber(String number) {
        return null;
    }

    public void readFromFile(String s) {

    }
}
