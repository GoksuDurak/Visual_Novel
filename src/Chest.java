public class Chest extends Items implements Collectable {
    public Chest(String name, Vector2 position) {
        super(name, position);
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
        //char
        return '£';
    }

    @Override
    public void collect() {
        //Para burada toplanıcak ve yok olacak
    }

}
