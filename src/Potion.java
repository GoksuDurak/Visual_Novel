public class Potion extends Items implements Collectable {

    public Potion(String name, Vector2 position) {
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
        return '}';
    }

    @Override
    public void collect() {
        //Para burda toplanıcak ve yok olacak
    }
}
