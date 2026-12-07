package pixelart;

public class GenerateCodeCommand implements Command {
    private final PixelGrid grid;

    public GenerateCodeCommand(PixelGrid grid) { this.grid = grid; }

    @Override
    public void execute() {
        StringBuilder sb = new StringBuilder("int[][] pixelArt = {\n");
        for (int r = 0; r < PixelGrid.SIZE; r++) {
            sb.append("    {");
            for (int c = 0; c < PixelGrid.SIZE; c++) {
                sb.append(grid.isOn(r, c) ? 1 : 0);
                if (c < PixelGrid.SIZE - 1) sb.append(", ");
            }
            sb.append(r < PixelGrid.SIZE - 1 ? "},\n" : "}\n");
        }
        sb.append("};");
        System.out.println(sb);
    }
}
