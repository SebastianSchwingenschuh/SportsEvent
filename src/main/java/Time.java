public class Time implements Comparable<Time>{
    private int hours;
    private int minutes;
    private int seconds;

//    public Time(int hours, int minutes, int seconds) {
//        this.setHours(hours);
//        this.setMinutes(minutes);
//        this.setSeconds(seconds);
//    }

    public Time() {
        this.setHours(23);
        this.setMinutes(59);
        this.setSeconds(59);
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        if(hours < 0 || hours > 23){
            this.hours = 23;
        }
        else{
            this.hours = hours;
        }
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        if(minutes < 0 || minutes > 59){
            this.minutes = 59;
        }
        else{
            this.minutes = minutes;
        }
    }

    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(int seconds) {
        if(seconds < 0 || seconds > 59){
            this.seconds = 59;
        }
        else{
            this.seconds = seconds;
        }
    }

    public static Time parse(String s){
        Time result = new Time();
        if(s == null || s.isEmpty()){
            return result;
        }
        String[] parts = s.split(":");
        if(parts.length != 2 && parts.length != 3){
            return result;
        }

        try{
            int hours = 0;
            int minutes = 0;
            int seconds = 0;

            if(parts.length == 3){
                hours = Integer.parseInt(parts[0]);
                minutes = Integer.parseInt(parts[1]);
                seconds = Integer.parseInt(parts[2]);
            } else if (parts.length == 2){
                minutes = Integer.parseInt(parts[0]);
                seconds = Integer.parseInt(parts[1]);
            }

            result = new Time();

            result.setHours(hours);
            result.setMinutes(minutes);
            result.setSeconds(seconds);
        } catch(NumberFormatException e){
            return result = new Time();
        }
        return result;
    }

    public int getTotalSeconds() {
        int totalSeconds = 0;
        totalSeconds += getHours() * 60 * 60;
        totalSeconds += getMinutes() * 60;
        totalSeconds += getSeconds();
        return totalSeconds;
    }

    @Override
    public int compareTo(Time o) {
        int thisTotal = this.getTotalSeconds();
        int otherTotal = o.getTotalSeconds();

        return Integer.compare(thisTotal, otherTotal);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
