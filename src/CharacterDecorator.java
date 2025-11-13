public abstract class CharacterDecorator extends Character {
    protected Character decoratedCharacter;

    public CharacterDecorator(Character character) {
        super(character.getName(), character.getAge(), character.getSize());
        this.decoratedCharacter = character;
        this.position = character.getPosition();
    }

    @Override
    public String getAbilities() {
        return decoratedCharacter.getAbilities();
    }
}
