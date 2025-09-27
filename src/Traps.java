public class Traps extends Items implements Damaging {

    public Traps(String name, Vector2 pos) {
        super(name, pos);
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
        return '$';
    }

    @Override
    public void giveDamage() {

    }
}
