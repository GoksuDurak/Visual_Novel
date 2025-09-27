public abstract class Items {
    protected String name;
    protected Vector2 position;

    public Items(String name, Vector2 position) {
        this.name = name;
        this.position = position;
    }

    public abstract String getName();
    public abstract Vector2 getPos();
    public abstract void setPos(Vector2 pos);
    public abstract char getChar();
}
