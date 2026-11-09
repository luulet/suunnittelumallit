package computer;

public class OfficeComputerBuilder implements ComputerBuilder {
    private final Computer computer = new Computer();

    public void buildProcessor() { computer.setProcessor("Intel Core i5-12400"); }
    public void buildRAM() { computer.setRamGb(16); }
    public void buildHardDrive() { computer.setHardDrive("512 GB SSD"); }
    public void buildGraphicsCard() { computer.setGraphicsCard("Integrated Intel UHD Graphics"); }
    public void buildOperatingSystem() { computer.setOperatingSystem("Windows 11 Pro"); }
    public Computer getComputer() { return computer; }
}
