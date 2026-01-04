public class Triathlete extends Athlete {
    private TriathlonDiscipline discipline;


    public Triathlete(String raceNumber, String name, Time time, TriathlonDiscipline discipline) {
        super(raceNumber, name, time);
        this.setDiscipline(discipline);
    }

    public TriathlonDiscipline getDiscipline() {
        return discipline;
    }

    private void setDiscipline(TriathlonDiscipline discipline) {
        this.discipline = discipline;
    }
}
