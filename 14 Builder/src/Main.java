import computer.*;

public class Main {
    public static void main(String[] args) {
        Computer gaming = new ComputerDirector(new GamingComputerBuilder()).constructComputer();
        Computer office = new ComputerDirector(new OfficeComputerBuilder()).constructComputer();

        System.out.println("=== Gaming computer ===");
        System.out.println(gaming);
        System.out.println();
        System.out.println("=== Office computer ===");
        System.out.println(office);
    }
}