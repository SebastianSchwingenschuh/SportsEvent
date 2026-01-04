public class Triathlete extends Athlete {
    private TriathlonDiscipline discipline;


    public Triathlete(String raceNumber, String name, Time time, TriathlonDiscipline discipline) {
        //new Triathlete("40R", "Klara Oberhumer", Time.parse("0:58:26"), TriathlonDiscipline.RUN);
        String toDelete = raceNumber.substring(raceNumber.length()-1);
        raceNumber = raceNumber.replace(toDelete, "");
        super(raceNumber, name, time);
        this.setDiscipline(discipline);
    }

    @Override
    public String getRaceNumber() {
        String result = super.getRaceNumber();
        result += this.discipline.toString().substring(0, 1);
        return result;
    }

    public TriathlonDiscipline getDiscipline() {
        return discipline;
    }

    private void setDiscipline(TriathlonDiscipline discipline) {
        this.discipline = discipline;
    }

    @Override
    public String toString() {
        //"SWIM #2S 00:14:57: Julia Schaffelhofer", this.triaSchaffelhofer.toString()

        String result = discipline.toString();
        return String.format("%s %s", result, super.toString());
    }

    @Override
    public int compareTo(Athlete o) {
        Triathlete other = (Triathlete) o;
        if(!this.discipline.equals(other.discipline)) {
            return discipline.compareTo(other.discipline);
        }
        return super.compareTo(other);
    }
}
