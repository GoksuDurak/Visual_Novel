import enigma.console.TextAttributes;

import java.awt.*;

public class Room {
    private int row,col;
    private char[][] grid;
    private Game game;
    private Pixel pixel;
    private Entity player;
    private Object[][] objects;

    public Room(int row, int col, Game game, Color pixelColor, Entity player) {
        this.row = row;
        this.col = col;
        this.game = game;
        grid = new char[row][col];
        pixel = new Pixel(pixelColor);
        objects = new Object[row][col];
        this.player = player;
        start();
    }

    public void start() {
        createRoom();
        while(true) {
            game.Clear();
            printRoom();
            if (player instanceof Player) {
                if (game.isMovedRight()) {
                    if (objects[player.position.getY()][player.position.getX() + 1] instanceof Impenetrable) {
                        game.setMovedRight(false);
                        continue;
                    }
                    if (objects[player.position.getY()][player.position.getX() + 1] != null) {
                        if (objects[player.position.getY()][player.position.getX() + 1] instanceof Temproray) {
                            if (((Temproray) objects[player.position.getY()][player.position.getX() + 1]).getTemprorary()) {
                                //If it was died or destructed.
                                objects[player.position.getY()][player.position.getX() + 1] = null;
                            }
                            grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                            ((Player) player).move(1, 0);
                            grid[player.position.getY()][player.position.getX()] = player.getChar();
                            game.setMovedRight(false);
                            continue;
                        }
                    }
                    grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                    ((Player) player).move(1,0);
                    grid[player.position.getY()][player.position.getX()] = player.getChar();
                    game.setMovedRight(false);
                }
                if (game.isMovedLeft()) {
                    if (objects[player.position.getY()][player.position.getX() - 1] instanceof Impenetrable) {
                        game.setMovedLeft(false);
                        continue;
                    }
                    if (objects[player.position.getY()][player.position.getX() - 1] != null) {
                        if (objects[player.position.getY()][player.position.getX() - 1] instanceof Temproray) {
                            if (((Temproray) objects[player.position.getY()][player.position.getX() - 1]).getTemprorary()) {
                                //If it was died or destructed.
                                objects[player.position.getY()][player.position.getX() - 1] = null;
                            }
                            grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                            ((Player) player).move(-1, 0);
                            grid[player.position.getY()][player.position.getX()] = player.getChar();
                            game.setMovedLeft(false);
                            continue;
                        }
                    }
                    grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                    ((Player) player).move(-1,0);
                    grid[player.position.getY()][player.position.getX()] = player.getChar();
                    game.setMovedLeft(false);
                }
                if (game.isMovedDown()) {
                    if (objects[player.position.getY() + 1][player.position.getX()] instanceof Impenetrable) {
                        game.setMovedDown(false);
                        continue;
                    }
                    if (objects[player.position.getY() + 1][player.position.getX()] != null) {
                        if (objects[player.position.getY() + 1][player.position.getX()] instanceof Temproray) {
                            if (((Temproray) objects[player.position.getY() + 1][player.position.getX()]).getTemprorary()) {
                                //If it was died or destructed.
                                objects[player.position.getY() + 1][player.position.getX()] = null;
                            }
                            grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                            ((Player) player).move(0, 1);
                            grid[player.position.getY()][player.position.getX()] = player.getChar();
                            game.setMovedDown(false);
                            continue;
                        }
                    }
                    grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                    ((Player) player).move(0,1);
                    grid[player.position.getY()][player.position.getX()] = player.getChar();
                    game.setMovedDown(false);
                }
                if (game.isMovedUp()) {
                    if (objects[player.position.getY() - 1][player.position.getX()] instanceof Impenetrable) {
                        game.setMovedUp(false);
                        continue;
                    }
                    if (objects[player.position.getY() - 1][player.position.getX()] != null) {
                        if (objects[player.position.getY() - 1][player.position.getX()] instanceof Temproray) {
                            if (((Temproray) objects[player.position.getY() - 1][player.position.getX()]).getTemprorary()) {
                                //If it was died or destructed.
                                objects[player.position.getY() - 1][player.position.getX()] = null;
                            }
                            grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                            ((Player) player).move(0, -1);
                            grid[player.position.getY()][player.position.getX()] = player.getChar();
                            game.setMovedUp(false);
                            continue;
                        }
                    }
                    grid[player.position.getY()][player.position.getX()] = pixel.getValue();
                    ((Player) player).move(0,-1);
                    grid[player.position.getY()][player.position.getX()] = player.getChar();
                    game.setMovedUp(false);
                }
            }

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void createRoom() {
        Items wall;
        Entity entity;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (i == 0 || i == row - 1) {
                    wall = new Wall("wall",new Vector2(j,i),'─');
                    objects[i][j] = wall;
                    grid[i][j] =  wall.getChar();
                } else {
                    if (j == 0 || j == col - 1) {
                        wall = new Wall("wall",new Vector2(j,i),'│');
                        objects[i][j] = wall;
                        grid[i][j] = wall.getChar();
                    } else {
                        grid[i][j] = pixel.getValue();
                    }
                }
            }
        }
        wall = new Wall("wall",new Vector2(0,0),'┌');
        objects[0][0] = wall;
        grid[0][0] = wall.getChar();

        wall = new Wall("wall",new Vector2(0,row - 1),'└');
        objects[row - 1][0] = wall;
        grid[row - 1][0] = wall.getChar();

        wall = new Wall("wall",new Vector2(col - 1,0),'┐');
        objects[0][col - 1] = wall;
        grid[0][col - 1] = wall.getChar();

        wall = new Wall("wall",new Vector2(col - 1,row - 1),'┘');
        objects[row - 1][col - 1] = wall;
        grid[row - 1][col - 1] = wall.getChar();

        grid[player.position.getY()][player.position.getX()] = player.getChar();
        entity = new Enemy("Gobulin","goblin",2000,150,new Vector2(14,18));
        objects[18][14] = entity;
        grid[18][14] = entity.getChar();
    }

    public void printRoom() {
        for (int i = 0; i < row; i++) {
            game.enigmaConsole.getTextWindow().setCursorPosition(30,10 + i);
            for (int j = 0; j < col; j++) {
                if (objects[i][j] instanceof Temproray) {
                    if (objects[i][j] != null) {
                        if (objects[i][j] instanceof Enemy) {
                            grid[i][j] = ((Enemy) objects[i][j]).getChar();
                        }
                    }
                }
                if (grid[i][j] == 'T' || grid[i][j] == 'E') {
                    game.enigmaConsole.setTextAttributes(new TextAttributes(Color.BLACK,pixel.getColor()));
                } else if (pixel.getValue() == grid[i][j]) {
                    game.enigmaConsole.setTextAttributes(new TextAttributes(pixel.getColor()));
                }
                System.out.print(grid[i][j]);
                game.enigmaConsole.setTextAttributes(new TextAttributes(Color.WHITE));
            }
            System.out.println();
        }
        game.enigmaConsole.getTextWindow().setCursorPosition(0,0);
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }
}
