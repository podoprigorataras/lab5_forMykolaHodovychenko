package ua.opnu;

class TimeSpan {
    private int hours;
    private int minutes;
    public TimeSpan() {
    }
    public TimeSpan(int minutes) {
        if (minutes >= 60) {
            int hours = minutes / 60;
            this.minutes = minutes - (hours * 60);
            this.hours = hours;
        }
        else {
            this.minutes = minutes;
        }
    }
    public TimeSpan(int hours, int minutes) {
        this.minutes = minutes;
        this.hours = hours;
        if (this.minutes >= 60) {
            this.hours += this.minutes/60;
            this.minutes %= 60;
        }
    }
    public TimeSpan(TimeSpan span) {
        this.hours = span.getHours();
        this.minutes = span.getMinutes();
    }
    public int getHours() {
        return this.hours;
    }
    public int getMinutes() {
        return this.minutes;
    }
    public void add(int hours, int minutes) {
        if (hours >= 0 && minutes >= 0) {
            this.minutes += minutes;
            if (this.minutes >= 60) {
                hours += this.minutes / 60;
                this.hours += hours;
                this.minutes %= 60;
                return;
            }
            this.hours += hours;
        }
    }
    public void add(int minutes) {
        add(0, minutes);
    }
    public void add(TimeSpan span) {
        int hours = span.getHours();
        int minutes = span.getMinutes();
        add(hours, minutes);
    }
    public void subtract(int hours, int minutes) {
        if (hours >= 0 && minutes >= 0) {
            if (minutes >= 60) {
                hours += minutes / 60;
                minutes %= 60;
            }
            if (hours > this.hours) {
                return;
            }
            if (minutes > this.minutes) {
                hours += 1;
                if (hours > this.hours) {
                    return;
                }
                this.minutes += 60;
            }
            this.minutes -= minutes;
            this.hours -= hours;
        }
    }
    public void subtract(int minutes) {
        subtract(0, minutes);
    }
    public void subtract(TimeSpan span) {
        int hours = span.getHours();
        int minutes = span.getMinutes();
        subtract(hours, minutes);
    }
    public double getTotalHours() {
        double minutes = this.minutes;
        return minutes / 60 + this.hours;
    }
    public int getTotalMinutes() {
        return this.hours * 60 + this.minutes;
    }
    public void scale(int factor) {
        if (factor > 0) {
            this.hours *= factor;
            this.minutes *= factor;
            if (this.minutes >= 60) {
                int hours = this.minutes / 60;
                this.hours += hours;
                this.minutes %= 60;
            }
        }
    }
}