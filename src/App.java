import javax.swing.*;  //it will create windows 
public class App {
    public static void main(String[] args) throws Exception {
        int boardWidth = 600 ;
        int boardHeight = boardWidth ;  // it sets the heigth of the frame = 600 in px
        JFrame frame = new JFrame("Snake");
        frame.setLocationRelativeTo(null); // it will opens the window at the center ones
        frame.setVisible(true);
        frame.setSize(boardWidth , boardHeight);
        frame.setResizable(false); //windows frame doesnot srink and exoand it will at fixed position
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        SnakeGame snakeGame = new SnakeGame(boardWidth,boardHeight);
        frame.add(snakeGame);
        frame.pack();
        snakeGame.requestFocus();

    }
}
