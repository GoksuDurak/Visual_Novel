import java.util.Scanner;

public class GamePlay {
    private final Game game;
    private Scanner scanner;
    private boolean gameFinished = false;
    private  Entity player;
    public GamePlay(Game game, Scanner scanner) {
        this.game = game;
        this.scanner = scanner;
    }

    public void start() {
        game.Clear();
        SparseMatris sp = new SparseMatris();
        sp.addElement(1,2,"A");
        sp.addElement(3,4,"B");
        sp.addElement(5,6,"C");
        sp.addElement(7,8,"D");
        sp.display();
        Items money = new Money("money",new Vector2(3,4));
        System.out.println(money.getName() + " " + money.getPos());
        money.setPos(new Vector2(3,3));
        System.out.println(money.getName() + " " + money.getPos());
        System.out.println("New Game Start");
        String playerName = scanner.nextLine();
        player = new Player(200,200,playerName,200,100,0,"Player",0,new Vector2(3,5));
        Entity elf = new Npc("Elf","Elfina",new Vector2(3,6));
        Entity golbin = new Enemy("Gobo","Goblin",150,300,new Vector2(4,5));

        player.showInfo();
        elf.showInfo();
        golbin.showInfo();

        Vector2 position = new Vector2(0,0);
        System.out.println(position.getX());
        System.out.println(position.getY());
        position.setVector2(new Vector2(3,4));
        System.out.println(position.getX());
        System.out.println(position.getY());

        game.Clear();
        while (!gameFinished) {
            game.Clear();
            Level level = new Level(game, player);
            level.createWorld();
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
