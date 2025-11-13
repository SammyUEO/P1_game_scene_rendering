public class HumanFactory extends CharacterFactory {
    
    @Override
    public Character createCharacter(String name, int age, Size size) {
        return new Human(name, age, size);
    }
}
