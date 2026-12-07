package pixelart;

/** Receiver: holds pixel state and cursor position. */
public class PixelGrid {
    public static final int SIZE = 8;
    private final boolean[][] pixels = new boolean[SIZE][SIZE];
    private int cursorRow = 0;
    private int cursorCol = 0;

    public void moveCursor(int dRow, int dCol) {
        cursorRow = Math.max(0, Math.min(SIZE - 1, cursorRow + dRow));
        cursorCol = Math.max(0, Math.min(SIZE - 1, cursorCol + dCol));
    }

    public void toggle() {
        pixels[cursorRow][cursorCol] = !pixels[cursorRow][cursorCol];
    }

    public boolean isOn(int row, int col) {
        return pixels[row][col];
    }

    public int getCursorRow() { return cursorRow; }

    public int getCursorCol() { return cursorCol; }
}
