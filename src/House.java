public class House implements GameObject {
    protected Position position;
    protected Size size;
    protected String material;
    protected String roofType;

    public House(Position position, Size size, String material, String roofType) {
        this.position = position;
        this.size = size;
        this.material = material;
        this.roofType = roofType;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public Size getSize() {
        return size;
    }

    @Override
    public String getDescription() {
        return "House made of " + material + " with " + roofType + " roof";
    }

    @Override
    public void render() {
        System.out.println("House:");
        System.out.println("Position: " + position);
        System.out.println("Size: " + size);
        System.out.println("Material: " + material);
        System.out.println("Roof: " + roofType);
    }
}
