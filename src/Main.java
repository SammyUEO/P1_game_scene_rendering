public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   GAME SCENE RENDERING DEMO");
        System.out.println("========================================");

        // Board size (width, length)
        int boardWidth = 50;
        int boardLength = 50;
        
        // Scene type (European, Asian, African)
        String sceneType = "Asian";
        
        // Number of houses
        int numberOfHouses = 6;
        
        // Number of characters and groups
        int numberOfCharacters = 3;
        int numberOfGroups = 1;

        System.out.println("\n--- INPUT PARAMETERS ---");
        System.out.println("Board size: " + boardWidth + "x" + boardLength);
        System.out.println("Scene type: " + sceneType);
        System.out.println("Number of houses: " + numberOfHouses);
        System.out.println("Number of characters: " + numberOfCharacters);
        System.out.println("Number of groups: " + numberOfGroups);

        // SINGLETON - Obtinem instanta unica a Board
        Board board = Board.getInstance();
        board.initialize(boardWidth, boardLength);
        System.out.println("\n✓ Board initialized (" + boardWidth + "x" + boardLength + ")");

        // BUILDER + ABSTRACT FACTORY - Construim scena cu input-urile
        System.out.println("\n--- Building " + sceneType + " Scene ---");
        SceneBuilder sceneBuilder = new SceneBuilder();
        sceneBuilder
            .setSceneType(sceneType)
            .setNumberOfHouses(numberOfHouses)
            .setSpaceBetweenHouses(3)
            .build();

        // FACTORY METHOD - Cream personaje folosind factories (conform input)
        System.out.println("\n--- Creating Characters ---");
        CharacterFactory humanFactory = new HumanFactory();
        CharacterFactory elfFactory = new ElfFactory();

        Character human1 = humanFactory.createAndRegister("Andrei", 25, new Size(2, 2));
        Character human2 = humanFactory.createAndRegister("Maria", 22, new Size(2, 2));
        Character elf1 = elfFactory.createAndRegister("Legolas", 100, new Size(2, 2));
        
        System.out.println("✓ Created: " + human1.getName() + " (" + human1.getDescription() + ")");
        System.out.println("✓ Created: " + human2.getName() + " (" + human2.getDescription() + ")");
        System.out.println("✓ Created: " + elf1.getName() + " (" + elf1.getDescription() + ")");

        // DECORATOR - Adaugam abilitati personajelor
        System.out.println("\n--- Enhancing Characters with Abilities ---");
        Character warrior = new WarriorDecorator(human1);
        Character mage = new MagicDecorator(elf1);
        
        System.out.println(warrior.getName() + " abilities: " + warrior.getAbilities());
        System.out.println(mage.getName() + " abilities: " + mage.getAbilities());

        // COMMAND - Mutam personaje folosind comenzi
        System.out.println("\n--- Moving Characters with Commands ---");
        CommandInvoker invoker = new CommandInvoker();

        // Incercam sa mutam human1 la (10, 10)
        Command move1 = new MoveCommand(human1, 10, 10);
        invoker.executeCommand(move1);

        // Incercam sa mutam human2 la (15, 15)
        Command move2 = new MoveCommand(human2, 15, 15);
        invoker.executeCommand(move2);

        // Incercam sa mutam elf1 intr-o pozitie care ar putea fi ocupata
        Command move3 = new MoveCommand(elf1, 20, 20);
        invoker.executeCommand(move3);

        // COMPOSITE - Cream un grup de personaje
        System.out.println("\n--- Creating Character Groups ---");
        CharacterGroup squad = new CharacterGroup("Alpha Squad");
        squad.addMember(human1);
        squad.addMember(human2);
        board.addObject(squad);
        System.out.println("✓ Created group: " + squad.getDescription());

        // Incercam sa mutam intregul grup
        System.out.println("\n--- Moving Group ---");
        Command moveGroup = new MoveCommand(squad, 5, 30);
        invoker.executeCommand(moveGroup);

        // UNDO - Anulam ultima comanda
        System.out.println("\n--- Testing Undo ---");
        invoker.undoLastCommand();

        // Incercam sa mutam un personaj peste o casa (ar trebui sa esueze)
        System.out.println("\n--- Testing Collision Detection ---");
        if (board.getObjects().size() > 0) {
            // Gasim prima casa
            GameObject firstHouse = null;
            for (GameObject obj : board.getObjects()) {
                if (obj instanceof House) {
                    firstHouse = obj;
                    break;
                }
            }
            
            if (firstHouse != null) {
                Position housePos = firstHouse.getPosition();
                System.out.println("Attempting to move character to house position: " + housePos);
                Command invalidMove = new MoveCommand(elf1, housePos.getX(), housePos.getY());
                invoker.executeCommand(invalidMove);
            }
        }

        // RENDER - Afisam tot ce e pe tabla
        System.out.println("\n\n========================================");
        System.out.println("   FINAL BOARD STATE");
        System.out.println("========================================");
        board.render();

        // Demonstram ierarhia de grupuri (Composite)
        System.out.println("\n--- Creating Nested Groups (Legion) ---");
        CharacterGroup legion = new CharacterGroup("First Legion");
        legion.addMember(squad);
        
        Character human3 = humanFactory.createAndRegister("Ion", 30, new Size(2, 2));
        human3.moveTo(35, 35);
        legion.addMember(human3);
        
        System.out.println("\n=== Legion Structure ===");
        legion.render();

        System.out.println("\n========================================");
        System.out.println("   DESIGN PATTERNS USED:");
        System.out.println("========================================");
        System.out.println("1. SINGLETON - Board (o singura instanta)");
        System.out.println("2. FACTORY METHOD - HumanFactory, ElfFactory");
        System.out.println("3. ABSTRACT FACTORY - SceneFactory pentru diferite tipuri de scene");
        System.out.println("4. BUILDER - SceneBuilder pentru constructia scenelor");
        System.out.println("5. COMPOSITE - CharacterGroup pentru ierarhie de grupuri");
        System.out.println("6. DECORATOR - WarriorDecorator, MagicDecorator pentru abilitati");
        System.out.println("7. COMMAND - MoveCommand cu undo pentru mutari");
        System.out.println("========================================");
    }
}
