public abstract class CharacterFactory {
    
    // Factory method - va fi implementat de subclase
    public abstract Character createCharacter(String name, int age, Size size);
    
    // Metoda template care foloseste factory method
    public Character createAndRegister(String name, int age, Size size) {
        Character character = createCharacter(name, age, size);
        Board.getInstance().addObject(character);
        return character;
    }
}
