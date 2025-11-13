public class AsianSceneFactory implements SceneFactory {
    
    @Override
    public House createHouse(Position position, Size size) {
        return new House(position, size, "bamboo", "pagoda-style");
    }

    @Override
    public String getSceneType() {
        return "Asian";
    }
}
