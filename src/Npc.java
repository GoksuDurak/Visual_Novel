public class Npc extends Entity {
    private final String type;

    public Npc(String type, String name, Vector2 position) {
        super(name,position);
        this.type = type;
    }

    @Override
    public void interact() {

    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void showInfo() {
        System.out.println("Name: " + name + "\nType: "+ type  + "\nPosition: " + position.toString());
    }

    @Override
    public char getChar() {
        return 'N';
    }

}
