public class Human extends Character {
    
    public Human(String name, int age, Size size) {
        super(name, age, size);
    }

    @Override
    public String getDescription() {
        return "Human";
    }
}
