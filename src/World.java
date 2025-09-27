import java.awt.*;

public class World {
    private Room[][] rooms;
    private String type;
    private Game game;
    private int row, col;
    private Room room;
    private Color pixelColor;
    private Entity player;

    public World(String type, Game game, int row, int col, Entity player) {
        this.type = type;
        this.game = game;
        this.row = row;
        this.col = col;
        rooms = new Room[row][col];
        this.player = player;
        for (int r = 0; r < row; r++) {}
    }

    public void start() {
        fillRooms();
    }

    public Room createRoom() {
        int roomRow = 20;
        int roomCol = 30;
        determineColor();
        room = new Room(roomRow, roomCol, game, pixelColor, player);
        return room;
    }

    public void fillRooms() {
        for (int i = 0; i < rooms.length; i++) {
            for (int j = 0; j < rooms[i].length; j++) {
                rooms[i][j] = createRoom();
            }
        }
    }

    public void determineColor() {
        if (type.equals("Dungeon")) {
            pixelColor = new Color(255, 255, 255);
        }
    }
}
