public class Level {
    private World world;
    private Game game;
    private Entity player;

    public Level(Game game, Entity player) {
        this.game = game;
        this.player = player;
    }

    public void createWorld() {
        world = new World("Dungeon", game, 10 ,10, player);
        world.start();
    }
}
