public interface SceneFactory {
    House createHouse(Position position, Size size);
    String getSceneType();
}
