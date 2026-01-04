public class Athlete implements Comparable<Athlete> {
    private String raceNumber;
    private String name;
    private Time time;

    public Athlete(String raceNumber, String name, Time time) {
        this.setRaceNumber(raceNumber);
        this.setName(name);
        this.setTime(time);
    }

    public String getRaceNumber() {
        return raceNumber;
    }

    private void setRaceNumber(String raceNumber) {
        this.raceNumber = raceNumber;
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public Time getTime() {
        return time;
    }

    private void setTime(Time time) {
        this.time = time;
    }

    @Override
    public int compareTo(Athlete o) {
        return 0;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
