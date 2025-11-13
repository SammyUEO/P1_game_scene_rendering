public class MoveCommand implements Command {
    private GameComponent component;
    private Position oldPosition;
    private int newX;
    private int newY;
    private boolean wasExecuted;

    public MoveCommand(GameComponent component, int newX, int newY) {
        this.component = component;
        this.newX = newX;
        this.newY = newY;
        this.oldPosition = new Position(component.getPosition().getX(), component.getPosition().getY());
        this.wasExecuted = false;
    }

    @Override
    public boolean execute() {
        System.out.println("\nExecuting move command...");
        wasExecuted = component.moveTo(newX, newY);
        return wasExecuted;
    }

    @Override
    public void undo() {
        if (wasExecuted) {
            System.out.println("\nUndoing move command...");
            component.moveTo(oldPosition.getX(), oldPosition.getY());
        } else {
            System.out.println("Cannot undo - command was not executed successfully");
        }
    }
}
