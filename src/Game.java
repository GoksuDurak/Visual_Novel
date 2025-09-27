import enigma.core.Enigma;
import enigma.event.TextMouseEvent;
import enigma.event.TextMouseListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.security.Key;

public class Game {
   public enigma.console.Console enigmaConsole = Enigma.getConsole("Mouse and Keyboard",140,40,20,1);
   public TextMouseListener textMouseListener;
   public KeyListener keyListener;

   // ------ Standard variables for mouse and keyboard ------
   public int mouse_pressed;          // mouse pressed?
   public int mousex, mousey;   // mouse text coords.
   public int key_pressed;   // key pressed?
   public int rkey;    // key   (for press/release)
   // ----------------------------------------------------
   public boolean isMouseActive = true;
   public boolean isMovedRight = false;
   public boolean isMovedLeft = false;
   public boolean isMovedUp = false;
   public boolean isMovedDown = false;

   Game() throws Exception {   // --- Contructor

      // ------ Standard code for mouse and keyboard ------ Do not change
      textMouseListener = new TextMouseListener() {
         public void mouseClicked(TextMouseEvent arg0) {
         }

         public void mousePressed(TextMouseEvent arg0) {
            if (isMouseActive) {
               mousex = arg0.getX();
               mousey = arg0.getY();
            }
         }

         public void mouseReleased(TextMouseEvent arg0) {
         }
      };
      enigmaConsole.getTextWindow().addTextMouseListener(textMouseListener);

      keyListener = new KeyListener() {
         public void keyTyped(KeyEvent e) {
         }

         public void keyPressed(KeyEvent e) {
            if (key_pressed == 0) {
               key_pressed = 1;
               rkey = e.getKeyCode();
            }

            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
               isMovedRight = true;
            }

            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
               isMovedLeft = true;
            }

            if (e.getKeyCode() == KeyEvent.VK_UP) {
               isMovedUp = true;
            }

            if (e.getKeyCode() == KeyEvent.VK_DOWN) {
               isMovedDown = true;
            }
         }


         public void keyReleased(KeyEvent e) {
         }
      };
      enigmaConsole.getTextWindow().addKeyListener(keyListener);
      // ----------------------------------------------------
   }

   public void Clear() {
      enigmaConsole.getTextWindow().setCursorPosition(0,0);
      for (int i = 0; i < enigmaConsole.getTextWindow().getRows() - 1; i++) {
         for (int j = 0; j < enigmaConsole.getTextWindow().getColumns() - 1; j++) {
            System.out.print(" ");
         }
         System.out.println();
      }
      enigmaConsole.getTextWindow().setCursorPosition(0,0);
   }

   public boolean isMovedDown() {
      return isMovedDown;
   }

   public void setMovedDown(boolean movedDown) {
      isMovedDown = movedDown;
   }

   public boolean isMovedLeft() {
      return isMovedLeft;
   }

   public void setMovedLeft(boolean movedLeft) {
      isMovedLeft = movedLeft;
   }

   public boolean isMovedUp() {
      return isMovedUp;
   }

   public void setMovedUp(boolean movedUp) {
      isMovedUp = movedUp;
   }

   public boolean isMovedRight() {
      return isMovedRight;
   }

   public void setMovedRight(boolean movedRight) {
      isMovedRight = movedRight;
   }


}

