public class WarriorDecorator extends CharacterDecorator {
    
    public WarriorDecorator(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return super.getAbilities() + ", warrior skills";
    }

    @Override
    public String getDescription() {
        return decoratedCharacter.getDescription() + " (Warrior)";
    }

    @Override
    public void render() {
        decoratedCharacter.render();
        System.out.println("Enhanced with: warrior skills");
    }
}
