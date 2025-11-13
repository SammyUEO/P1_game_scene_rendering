public class Elf extends Character {
    
    public Elf(String name, int age, Size size) {
        super(name, age, size);
    }

    @Override
    public String getDescription() {
        return "Elf";
    }
}
