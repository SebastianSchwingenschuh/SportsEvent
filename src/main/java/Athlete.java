import java.util.Objects;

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
        if(this.equals(o)){ //hashcode bildet sich nur aus id
            return 0;
        } else if(this.time.compareTo(o.getTime()) == 0){
            return this.raceNumber.compareTo(o.getRaceNumber());
        }

        return this.time.compareTo(o.getTime());
    }

    @Override
    public String toString() {
        // "#4 02:01:39: Eliud Kipchoge", bestMarathonRunner.toString()
        return String.format("#%d %s: %s", Integer.parseInt(this.getRaceNumber()), this.getTime(), this.getName());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Athlete athlete = (Athlete) o;
        return Objects.equals(raceNumber, athlete.raceNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(raceNumber);
    }
}
