public class AthleteFactory {
    public static Athlete createFromString(String s) {
        try {
            //Athlete athlete = AthleteFactory.createFromString("1053,Schuster Bernadette,SK VÖEST,0:18:15");
            //Athlete athlete = AthleteFactory.createFromString("1S,Jakob Durstberger,Dursti MP,18:34,SWIM");

            String[] parts = s.split(",");

            if (parts.length == 4) {
                String raceNumber = parts[0];
                String name = parts[1];
                Time time = Time.parse(parts[3]);

                return new Athlete(raceNumber, name, time);
            } else if (parts.length == 5) {
                String raceNumber = parts[0];
                String name = parts[1];
                Time time = Time.parse(parts[3]);
                TriathlonDiscipline discipline = TriathlonDiscipline.valueOf(parts[4]);

                return new Triathlete(raceNumber, name, time, discipline);
            } else {
                throw new SportsEventException("Exception occured while parsing line!");
            }
        } catch (Exception e) {
            throw new SportsEventException("Exception occured while parsing line!", e.getCause());
        }
    }
}
