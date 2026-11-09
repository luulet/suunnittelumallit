package computer;

public class Computer {
    private String processor;
    private int ramGb;
    private String hardDrive;
    private String graphicsCard;
    private String operatingSystem;

    public void setProcessor(String processor) { this.processor = processor; }
    public void setRamGb(int ramGb) { this.ramGb = ramGb; }
    public void setHardDrive(String hardDrive) { this.hardDrive = hardDrive; }
    public void setGraphicsCard(String graphicsCard) { this.graphicsCard = graphicsCard; }
    public void setOperatingSystem(String operatingSystem) { this.operatingSystem = operatingSystem; }

    @Override
    public String toString() {
        return "Processor: " + processor + "\n"
                + "RAM: " + ramGb + " GB\n"
                + "Hard drive: " + hardDrive + "\n"
                + "Graphics card: " + graphicsCard + "\n"
                + "Operating system: " + operatingSystem;
    }
}
