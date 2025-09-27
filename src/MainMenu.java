import java.util.Scanner;

public class MainMenu implements Menu {
    private final Game game;
    private final Scanner scanner;
    private GamePlay gamePlay;
    private String[] words;
    private int cursorx = 0;
    private int cursory = 0;

    public MainMenu(Game game, Scanner scanner) {
        this.game = game;
        this.scanner = scanner;
    }

    @Override
    public void showOptions() {
        words = new String[] {"New Game" , "Save", "Load", "Settings", "Help", "Exit"};
        cursorx = 3;
        cursory = 3;
        for (int i = 0; i < words.length; i++) {
            game.enigmaConsole.getTextWindow().setCursorPosition(cursorx, cursory + i);
            System.out.print(words[i]);
        }
    };

    @Override
    public void selectOption(boolean mouseActive) {
        int option = -1;
        while (true) {
            if (game.mousex >= cursorx && game.mousex <= cursorx + 7 && game.mousey == 3) {
                option = 0;
                break;
            } else if (game.mousex >= cursorx && game.mousex <= cursorx + 3 && game.mousey == 4) {
                option = 1;
                break;
            } else if (game.mousex >= cursorx && game.mousex <= cursorx + 3 && game.mousey == 5) {
                option = 2;
                break;
            } else if (game.mousex >= cursorx && game.mousex <= cursorx + 7 && game.mousey == 6) {
                option = 3;
                break;
            } else if (game.mousex >= cursorx && game.mousex <= cursorx + 3 && game.mousey == 7) {
                option = 4;
                break;
            } else if (game.mousex >= cursorx && game.mousex <= cursorx + 3 && game.mousey == 8) {
                option = 5;
                break;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        if (option == 0) {
            gamePlay = new GamePlay(game, scanner);
            gamePlay.start();
            game.isMouseActive = false;
        } else if (option == 1) {
            //Save
        } else if (option == 2) {
            //Load
        } else if (option == 3) {
            //Settings
        } else if (option == 4) {
            //Help
        } else {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.exit(0);
            //Exit
        }
    };
}
