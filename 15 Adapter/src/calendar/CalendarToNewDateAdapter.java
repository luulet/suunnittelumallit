package calendar;

import java.util.Calendar;

public class CalendarToNewDateAdapter implements NewDateInterface {
    private final Calendar calendar = Calendar.getInstance();

    public void setDay(int day) { calendar.set(Calendar.DAY_OF_MONTH, day); }

    // Month is 1-12 for the client; Calendar uses 0-11.
    public void setMonth(int month) { calendar.set(Calendar.MONTH, month - 1); }

    public void setYear(int year) { calendar.set(Calendar.YEAR, year); }

    public int getDay() { return calendar.get(Calendar.DAY_OF_MONTH); }

    public int getMonth() { return calendar.get(Calendar.MONTH) + 1; }

    public int getYear() { return calendar.get(Calendar.YEAR); }

    public void advanceDays(int days) { calendar.add(Calendar.DAY_OF_MONTH, days); }
}
