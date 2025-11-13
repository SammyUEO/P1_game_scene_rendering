public class AfricanSceneFactory implements SceneFactory {
    
    @Override
    public House createHouse(Position position, Size size) {
        return new House(position, size, "vaioaga/dirt", "stuf/cane");
    }

    @Override
    public String getSceneType() {
        return "African";
    }
}
