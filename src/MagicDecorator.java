public class MagicDecorator extends CharacterDecorator {
    
    public MagicDecorator(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return super.getAbilities() + ", magic powers";
    }

    @Override
    public String getDescription() {
        return decoratedCharacter.getDescription() + " (Mage)";
    }

    @Override
    public void render() {
        decoratedCharacter.render();
        System.out.println("Enhanced with: magic powers");
    }
}
