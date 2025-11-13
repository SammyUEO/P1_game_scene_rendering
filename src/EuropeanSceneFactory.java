public class EuropeanSceneFactory implements SceneFactory {
    
    @Override
    public House createHouse(Position position, Size size) {
        return new House(position, size, "concrete", "tile");
    }

    @Override
    public String getSceneType() {
        return "European";
    }
}
