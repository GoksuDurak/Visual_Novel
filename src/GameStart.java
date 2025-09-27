import java.util.Scanner;

public class GameStart {
    public static void main(String[] args) throws Exception {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        //Create menu
        Menu main_menu = new MainMenu(game , scanner);
        main_menu.showOptions();
        main_menu.selectOption(game.isMouseActive);

    }
}