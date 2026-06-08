// Represents a cell position on the board.
// Uses 0-based indices internally (x=row, y=col).
class Point {
    int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        // convert as 1-based for human-friendly display/debug.
        return "[" + (x + 1) + ", " + (y + 1) + "]";
    }
}