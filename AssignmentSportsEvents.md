# PROO 3 - Assignment: Sports Event

## Objective
Create a program for managing sports competitions and competitors.

## Things To Learn
* Choosing and using a suitable collection for a given problem.
* Reading data from `.csv`-files and applying the _Factory pattern_.
* Using a _logger_ based on a _Singleton_ pattern.

## Submission Guidelines
* Your implemented solution as **_zipped_** _IntelliJ_-project.

## Task

![](diagrams/diagram.png)

The organizers of Linz's greatest sports events have tasked you with creating a program to help them keep track of participating athletes and their times.

The program should consist of the following parts, listed in the suggested order of implementation:

1. `Time`
    * A time measurement consists of hours (legal range from $0$ to $23$), minutes (legal range from $0$ to $59$) and seconds (legal range from $0$ to $59$). Illegal values should be _corrected_ to the highest legal value.
    * Race times should be printed in the format `HH:mm:ss`.
        * Hint: You can use `%02d` as token in `String.format`.
    * By default, a new time measurement is `23:59:59`.
    * Using a _getter_-method, a race time should be converted into the total number of seconds. This should also be used to make times _comparable_.
    * A static _Factory-method_ `parse` allows creating a new `Time` object from strings of the form `(m)m:ss` and `(h)h:mm:ss`.
        * When something happens - e.g. incorrect number of colons, non-digit characters... - no exception should be thrown. Instead, a default time measurement (`23:59:59`) should be created.
1. `Athlete`
    * An _athlete_ should be represented by a race number, a name and a `Time` - all of these should be _read-only_.
    * The _equality_ of athletes should be established solely by their race number.
    * Athletes should be _comparable_ as follows:
        * If two athletes are _equal_ (i.e. have the same race number), they are also equal in terms of sort order.
        * Else, if two athletes have the same time measurement, they should be sorted by their race number.
        * Else, they are simply compared by their time.
1. `TriathlonDiscipline`
    * Since our program should also be used in the world-famous _Linz Triathlon_ at the picturesque _Pleschingersee_, we need to implement the triathlon disciplines: _swimming_, _cycling_ and _running_ - in that order!
    * Use an `enum` for this, and **make sure to use the order above**.
        * Note: You can then use `compareTo` to compare two disciplines by their order - e.g. the _swim_ leg comes before the _bike_ leg, which comes before the _run_ leg.
1. `Triathlete`
    * A _triathlete_ extends the functionality of an `Athlete` by having a _read-only_ `TriathlonDiscipline`.
    * The discipline is used in the `compareTo`-method of a triathlete:
        * When comparing two triathletes (check the _class_ of the passed parameters!), a _swimmer_ should always come before a _biker_, who always comes before a _runner_.
        * After that (or when comparing a triathlete with an athlete), the athlete's default comparison is used.
1. `AthleteFactory`
    * A _static Factory_-implementation should be able to create athletes and triathletes from _comma-seperated_ strings.
    * If something goes wrong (e.g. too many or too few values), a `SportsEventException` with a suitable message should be thrown.
1. `SportsEvent`
    * Now all parts come into a play: A _sports event_ should keep track of all athletes and provide various methods for the organizers.
    * Unfortunately, the organizers invested all their time working out, instead of investing their time into doing meaningful things like learning about the _Java Collection Framework_. This means, that **you need to take a look at the requirements and choose a suitable collection yourself!**
    * (Tri-)Athletes should be added using the `addAthlete` method. A `SportsEventException` should be thrown, when an athlete already passed the goal line!
    * The `getTopAthletes`-method should return a list of the $n$ best athletes (by using the ordering defined above).
    * The `getAthleteByRaceNumber`-method should return a specific athlete using his or her's race number or `null` if they can't be found.
    * The `readFromFile`-method should be read the lines from a _comma-seperated-value_-file and create _athletes_ based on them by using the `AthleteFactory`.
        * In case the file does not exist, catch the exception and _wrap_ it in an own `SportsEventException`.
1. `SimpleLogger`
    * Use _logging_ to make your program comprehensible - especially the important parts, i.e. reading, parsing and errors.
    * An exemplary output is provided.

Additionally, you are provided with a minimalistic `Main`-class that should be able to produce the following output.

## Example Output
```
= 12. Linz Triathlon =
Competitors: 59
1. SWIM #34S 00:11:59: Christoph Prem
2. SWIM #28S 00:13:42: Peter Pötsch
3. SWIM #33S 00:14:52: Thomas Skarzynski
4. SWIM #29S 00:14:53: Judith Schmidsberger
5. SWIM #2S 00:14:57: Julia Schaffelhofer
6. SWIM #37S 00:15:43: Fabian Hornaus
7. SWIM #25S 00:17:03: Michal Karpowicz
8. SWIM #35S 00:17:08: Erwin Schwarzbauer
9. SWIM #23S 00:17:11: Joanna Planke
10. SWIM #40S 00:17:13: Margit Käferböck
11. SWIM #31S 00:17:41: Jaqueline Forster
12. SWIM #39S 00:18:33: Stefan Enzenebner
13. SWIM #1S 00:18:34: Jakob Durstberger
14. SWIM #26S 00:19:02: Daniela Weber
15. SWIM #21S 00:20:22: Michael Hausmann
16. SWIM #38S 00:20:31: Michael Kienberger
17. SWIM #32S 00:21:06: Stefan Jäger
18. SWIM #30S 00:21:15: Anne Weber
19. SWIM #24S 00:21:26: Chantal Kiefer
20. SWIM #13S 23:59:59: Carlo Pedersoli
21. BIKE #26B 01:05:38: Daniel Pettinger
22. BIKE #34B 01:09:49: Karl Tutschek
23. BIKE #2B 01:12:39: Andreas Madlmair
24. BIKE #33B 01:13:25: Karl Wakolm
25. BIKE #28B 01:16:18: Helmut Schürhagl
26. BIKE #37B 01:18:30: Hubert Lehenbauer
27. BIKE #29B 01:19:04: Manfred Mühlbacher
28. BIKE #21B 01:24:02: Roman Burgsteiner
29. BIKE #39B 01:24:23: Alexander Tohati
30. BIKE #25B 01:26:12: Harald Kindermann
31. BIKE #38B 01:26:16: Wolfgang Schneider
32. BIKE #35B 01:26:28: Herta Mair
33. BIKE #31B 01:27:11: Daniel Weinberger
34. BIKE #24B 01:27:12: Walter Müllner
35. BIKE #32B 01:29:41: Klaus Schönberger
36. BIKE #40B 01:30:05: Doris Weiß
37. BIKE #23B 01:34:21: Katrin Ecker
38. BIKE #1B 01:39:09: Markus Durstberger
39. BIKE #30B 01:54:08: Dietmar Endmayr
40. BIKE #12B 23:59:59: Jan Ullrich
41. RUN #34R 00:40:03: Stefan Füreder
42. RUN #33R 00:44:38: Thomas Aichbauer
43. RUN #29R 00:45:53: Thomas Pattinger
44. RUN #28R 00:46:58: Joseph Honeder
45. RUN #26R 00:47:09: Conrad Anderl
46. RUN #2R 00:47:11: Harald Seibert
47. RUN #25R 00:47:50: Werner Wetzlinger
48. RUN #24R 00:48:16: Walter Müllner
49. RUN #35R 00:50:26: Stephan Ott
50. RUN #32R 00:52:32: Lukas Koblmüller
51. RUN #23R 00:55:48: Bianca Tomani
52. RUN #39R 00:55:59: Stefan Brungraber
53. RUN #1R 00:56:22: Georg Durstberger
54. RUN #37R 00:56:25: Daniela Hornaus
55. RUN #38R 00:56:54: Christoph Strassmayer
56. RUN #31R 00:58:12: Angelika Gottinger
57. RUN #40R 00:58:26: Klara Oberhumer
58. RUN #21R 01:03:37: Wolfgang Pramhas
59. RUN #30R 01:13:44: Michaela Endmayr-Weber
```