import calendar.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NewDateInterface date = new CalendarToNewDateAdapter();
        date.setDay(1);
        date.setMonth(1);
        date.setYear(2026);
        print("Start date", date);

        date.advanceDays(45);
        print("After 45 days", date);

        date.advanceDays(400);
        print("After 400 more days", date);
    }

    private static void print(String label, NewDateInterface d) {
        System.out.println(label + ": " + d.getDay() + "." + d.getMonth() + "." + d.getYear());
    }
}