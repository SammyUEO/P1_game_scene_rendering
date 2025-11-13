import java.util.ArrayList;
import java.util.List;

// COMPOSITE PATTERN - grup de personaje (poate contine personaje sau alte grupuri)
public class CharacterGroup implements GameComponent, GameObject {
    private String groupName;
    private List<GameComponent> members;
    private Position position;

    public CharacterGroup(String groupName) {
        this.groupName = groupName;
        this.members = new ArrayList<>();
        this.position = new Position(0, 0);
    }

    public void addMember(GameComponent member) {
        members.add(member);
    }

    public void removeMember(GameComponent member) {
        members.remove(member);
    }

    public List<GameComponent> getMembers() {
        return members;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public Size getSize() {
        // Dimensiunea totala a grupului = suma dimensiunilor membrilor
        int totalWidth = 0;
        int totalLength = 0;
        for (GameComponent member : members) {
            Size memberSize = member.getSize();
            totalWidth += memberSize.getWidth();
            totalLength += memberSize.getLength();
        }
        return new Size(totalWidth, totalLength);
    }

    @Override
    public String getDescription() {
        return "Group: " + groupName + " with " + members.size() + " members";
    }

    @Override
    public boolean moveTo(int x, int y) {
        Position newPosition = new Position(x, y);
        Board board = Board.getInstance();
        
        // Scoate grupul din board temporar
        board.getObjects().remove(this);
        
        // Verifica daca toata dimensiunea grupului incape
        boolean canMove = board.isPositionFree(newPosition, this.getSize());
        
        if (canMove) {
            this.position = newPosition;
            
            // Muta fiecare membru relativ la pozitia grupului
            int offsetX = 0;
            int offsetY = 0;
            for (GameComponent member : members) {
                member.moveTo(x + offsetX, y + offsetY);
                offsetX += member.getSize().getWidth();
            }
            
            board.getObjects().add(this);
            System.out.println(groupName + " moved to " + newPosition);
            return true;
        } else {
            board.getObjects().add(this);
            System.out.println("Cannot move " + groupName + " to " + newPosition + " - not enough space!");
            return false;
        }
    }

    @Override
    public void render() {
        System.out.println("=== " + getDescription() + " ===");
        System.out.println("Group position: " + position);
        System.out.println("Total size: " + getSize());
        System.out.println("Members:");
        for (GameComponent member : members) {
            System.out.println("  - " + member.getDescription() + " at " + member.getPosition());
        }
    }
}
