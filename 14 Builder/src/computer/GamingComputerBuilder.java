package computer;

public class GamingComputerBuilder implements ComputerBuilder {
    private final Computer computer = new Computer();

    public void buildProcessor() { computer.setProcessor("AMD Ryzen 7 5800x3d"); }
    public void buildRAM() { computer.setRamGb(32); }
    public void buildHardDrive() { computer.setHardDrive("2 TB NVMe SSD"); }
    public void buildGraphicsCard() { computer.setGraphicsCard("NVIDIA RTX 5070"); }
    public void buildOperatingSystem() { computer.setOperatingSystem("Windows 10 Pro"); }
    public Computer getComputer() { return computer; }
}
