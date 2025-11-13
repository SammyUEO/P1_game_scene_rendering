import java.util.Stack;

public class CommandInvoker {
    private Stack<Command> commandHistory;

    public CommandInvoker() {
        this.commandHistory = new Stack<>();
    }

    public boolean executeCommand(Command command) {
        boolean result = command.execute();
        if (result) {
            commandHistory.push(command);
        }
        return result;
    }

    public void undoLastCommand() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop();
            lastCommand.undo();
        } else {
            System.out.println("No commands to undo");
        }
    }

    public int getHistorySize() {
        return commandHistory.size();
    }
}
