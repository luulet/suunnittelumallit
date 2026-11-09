import weather.DisplayObserver;
import weather.WeatherObserver;
import weather.WeatherStation;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        WeatherStation station = new WeatherStation();

        WeatherObserver observer1 = new DisplayObserver("Observer 1");
        WeatherObserver observer2 = new DisplayObserver("Observer 2");
        WeatherObserver observer3 = new DisplayObserver("Observer 3");

        station.addObserver(observer1);
        station.addObserver(observer2);
        station.addObserver(observer3);

        station.start();

        Thread.sleep(15000);

        System.out.println("Removing Observer 2");
        station.removeObserver(observer2);

        Thread.sleep(15000);

        station.stopStation();
    }
}

