import java.util.Random;

// BUILDER PATTERN
public class SceneBuilder {
    private SceneFactory sceneFactory;
    private int numberOfHouses;
    private int spaceBetweenHouses;
    private Random random;

    public SceneBuilder() {
        this.random = new Random();
    }

   
    public SceneBuilder setSceneType(String sceneType) {
        switch (sceneType.toLowerCase()) {
            case "european":
                this.sceneFactory = new EuropeanSceneFactory();
                break;
            case "asian":
                this.sceneFactory = new AsianSceneFactory();
                break;
            case "african":
                this.sceneFactory = new AfricanSceneFactory();
                break;
            default:
                this.sceneFactory = new EuropeanSceneFactory();
        }
        return this;
    }

    public SceneBuilder setNumberOfHouses(int numberOfHouses) {
        this.numberOfHouses = numberOfHouses;
        return this;
    }

    public SceneBuilder setSpaceBetweenHouses(int spaceBetweenHouses) {
        this.spaceBetweenHouses = spaceBetweenHouses;
        return this;
    }


    public void build() {
        Board board = Board.getInstance();
        Size boardSize = board.getBoardSize();

        System.out.println("\nBuilding " + sceneFactory.getSceneType() + " scene with " + numberOfHouses + " houses...");

        int housesPlaced = 0;
        int attempts = 0;
        int maxAttempts = numberOfHouses * 10; // Evita bucla infinita

        while (housesPlaced < numberOfHouses && attempts < maxAttempts) {
            attempts++;

            // Genereaza dimensiune si pozitie random pentru casa
            int houseWidth = 3 + random.nextInt(4); // 3-6
            int houseLength = 3 + random.nextInt(4); // 3-6
            Size houseSize = new Size(houseWidth, houseLength);

            int x = random.nextInt(Math.max(1, boardSize.getWidth() - houseWidth));
            int y = random.nextInt(Math.max(1, boardSize.getLength() - houseLength));
            Position housePosition = new Position(x, y);

            // Verifica daca pozitia e libera
            if (board.isPositionFree(housePosition, houseSize)) {
                House house = sceneFactory.createHouse(housePosition, houseSize);
                board.addObject(house);
                housesPlaced++;
                System.out.println("House " + housesPlaced + " placed at " + housePosition);
            }
        }

        if (housesPlaced < numberOfHouses) {
            System.out.println("Warning: Could only place " + housesPlaced + " houses (requested " + numberOfHouses + ")");
        }
    }
}
