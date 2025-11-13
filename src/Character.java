public abstract class Character implements GameObject, GameComponent {
    protected String name;
    protected int age;
    protected Position position;
    protected Size size;
    protected String abilities;

    public Character(String name, int age, Size size) {
        this.name = name;
        this.age = age;
        this.position = new Position(0, 0); // Pozitie initiala (0,0)
        this.size = size;
        this.abilities = "basic";
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public Size getSize() {
        return size;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAbilities() {
        return abilities;
    }

    // Metoda pentru a incerca sa mute personajul
    @Override
    public boolean moveTo(int x, int y) {
        Position newPosition = new Position(x, y);
        Board board = Board.getInstance();
        
        // Verifica daca pozitia este libera (excludem obiectul curent din verificare)
        board.getObjects().remove(this);
        boolean canMove = board.isPositionFree(newPosition, this.size);
        board.getObjects().add(this);
        
        if (canMove) {
            this.position = newPosition;
            System.out.println(name + " moved to " + newPosition);
            return true;
        } else {
            System.out.println("Cannot move " + name + " to " + newPosition + " - position occupied or out of bounds!");
            return false;
        }
    }

    @Override
    public void render() {
        System.out.println("Character: " + name);
        System.out.println("Type: " + getDescription());
        System.out.println("Age: " + age);
        System.out.println("Position: " + position);
        System.out.println("Size: " + size);
        System.out.println("Abilities: " + abilities);
    }
}
