public class Size {
    private int width;
    private int length;

    public Size(int width, int length) {
        this.width = width;
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    @Override
    public String toString() {
        return width + "x" + length;
    }
}
