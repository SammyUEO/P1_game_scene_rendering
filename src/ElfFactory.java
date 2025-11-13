public class ElfFactory extends CharacterFactory {
    
    @Override
    public Character createCharacter(String name, int age, Size size) {
        return new Elf(name, age, size);
    }
}
