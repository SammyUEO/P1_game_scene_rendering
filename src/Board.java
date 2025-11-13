import java.util.ArrayList;
import java.util.List;

// SINGLETON PATTERN - doar o singura tabla de joc
public class Board {
    private static Board instance;
    private Size boardSize;
    private List<GameObject> objects;

    // Constructor privat pentru Singleton
    private Board() {
        this.objects = new ArrayList<>();
    }

    // Metoda pentru a obtine instanta unica
    public static Board getInstance() {
        if (instance == null) {
            instance = new Board();
        }
        return instance;
    }

    public void initialize(int width, int length) {
        this.boardSize = new Size(width, length);
        this.objects.clear();
    }

    public void addObject(GameObject obj) {
        objects.add(obj);
    }

    public Size getBoardSize() {
        return boardSize;
    }

    // Verifica daca o pozitie este libera (nu se suprapune cu alt obiect)
    public boolean isPositionFree(Position pos, Size size) {
        // Verifica daca e in limitele tablei
        if (pos.getX() < 0 || pos.getY() < 0 ||
            pos.getX() + size.getWidth() > boardSize.getWidth() ||
            pos.getY() + size.getLength() > boardSize.getLength()) {
            return false;
        }

        // Verifica suprapunerea cu alte obiecte
        for (GameObject obj : objects) {
            if (checkOverlap(pos, size, obj.getPosition(), obj.getSize())) {
                return false;
            }
        }
        return true;
    }

    // Verifica daca doua obiecte se suprapun
    private boolean checkOverlap(Position pos1, Size size1, Position pos2, Size size2) {
        int x1 = pos1.getX();
        int y1 = pos1.getY();
        int x2 = pos1.getX() + size1.getWidth();
        int y2 = pos1.getY() + size1.getLength();

        int x3 = pos2.getX();
        int y3 = pos2.getY();
        int x4 = pos2.getX() + size2.getWidth();
        int y4 = pos2.getY() + size2.getLength();

        return !(x2 <= x3 || x1 >= x4 || y2 <= y3 || y1 >= y4);
    }

    // Afiseaza toate obiectele de pe tabla
    public void render() {
        System.out.println("\n=== BOARD RENDER ===");
        System.out.println("Board size: " + boardSize);
        System.out.println("Total objects: " + objects.size());
        System.out.println("-------------------");
        for (GameObject obj : objects) {
            obj.render();
            System.out.println("-------------------");
        }
    }

    public List<GameObject> getObjects() {
        return objects;
    }
}
