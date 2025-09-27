public abstract class Entity {
    protected String name;
    protected Vector2 position;

    public Entity(String name, Vector2 position) {
        this.name = name;
        this.position = position;
    }

    public abstract void interact();
    public abstract String getType();
    public abstract void showInfo();
    public abstract char getChar();
}
