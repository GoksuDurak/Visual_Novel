public class Wall extends Items  implements Impenetrable{
    private final char symbol;

    public Wall(String name, Vector2 pos, char symbol) {
        super(name, pos);
        this.symbol = symbol;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Vector2 getPos() {
        return position;
    }

    @Override
    public void setPos(Vector2 pos) {
        position = pos;
    }

    @Override
    public char getChar() {
        return symbol;
    }

    @Override
    public boolean getImpenetrable() {
        return true;
    }

}
