public interface GameComponent {
    Position getPosition();
    Size getSize();
    String getDescription();
    void render();
    boolean moveTo(int x, int y);
}
