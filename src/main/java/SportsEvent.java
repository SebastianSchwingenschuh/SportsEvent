import com.sun.jdi.event.StepEvent;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class SportsEvent {
    private HashMap<String, Athlete> athletes;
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
        return athletes.size();
    }

    public void addAthlete(Athlete athlete) {
        if(athletes.containsKey(athlete.getRaceNumber())) {
            throw new SportsEventException(String.format("Athlete #%s already crossed the finish line!",  athlete.getRaceNumber()));
        }

        athletes.put(athlete.getRaceNumber(), athlete);
    }

    public List<Athlete> getTopAthletes(int i) {
        if(i <= 0 || getParticipantCount() < 0) {
            return new ArrayList<>();
        }
        List<Athlete> topAthletes = new ArrayList<>(athletes.values());

        topAthletes.sort(Comparator.naturalOrder());
        if(i > topAthletes.size()) {
            return topAthletes;
        }
        return new ArrayList<>(topAthletes.subList(0, i));
    }

    public Athlete getAthleteByRaceNumber(String number) {
        for (Athlete athlete : athletes.values()) {
            if(athlete.getRaceNumber().equals(number)) {
                return athlete;
            }
        }
        return null;
    }

    public void readFromFile(String s) {
        try {
            List<String> lines = Files.readAllLines(Path.of(s));
            lines.removeFirst();    // header
            for (String line : lines) {
                addAthlete(AthleteFactory.createFromString(line));
            }
        } catch (IOException e) {
            throw new SportsEventException("Exception occurred while reading the file!", e);
        }
    }
}
