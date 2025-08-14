import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;  //it will randomly generating food on screen 
import javax.swing.*;
 
public class SnakeGame  extends JPanel implements ActionListener  , KeyListener{  //here we use Interface  ActionListener
    private class Tile{
        int x;
        int y;
        Tile(int x , int y){   //it will create two tiles one is for snake 
            this.x = x;        // other is for food
            this.y = y;
        }
    }
    int boardWidth ;
    int boardHeight;
    int tileSize = 25;

    //Snake 
    Tile snakeHead;
    ArrayList<Tile> snakeBody ;

    //Food
    Tile food;
    Random random;

    //game logic
    Timer gameLoop;
    int velocityx;
    int velocityy;


    
    SnakeGame(int boardWidth ,  int boardHeight){
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        setPreferredSize(new Dimension(this.boardWidth , this.boardHeight));
        setBackground(Color.black);
        addKeyListener(this);
        setFocusable(true);
        snakeHead = new Tile(5,5);
        snakeBody = new ArrayList<Tile>;
        food = new Tile(10,10);
        random = new Random();
        placeFood();

        gameLoop = new Timer(100 , this);
        gameLoop.start();
        velocityx= 0;
        velocityy= 1;
        
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    public void draw(Graphics g){
        //snake
        for(int i = 0 ; i < boardWidth/tileSize ;i++){
            g.drawLine(i*tileSize , 0, i*tileSize, boardHeight);  //vertically draw lines
            g.drawLine( 0 , i*tileSize , boardWidth, i*tileSize);  //Horizontally draw lines

        }
        //Food
        g.setColor(Color.red);
        g.fillRect(food.x*tileSize , food.y*tileSize, tileSize ,tileSize );

        //snake head 
        g.setColor(Color.green);
        g.fillRect(snakeHead.x*tileSize, snakeHead.y*tileSize , tileSize , tileSize);
        
        //snake body
        for(int i = 0 ; i< snakeBody.size();i++){
          Tile snakePart = snakeBody.get(i);
          g.fillRect(snakePart.x*tileSize , snakePart.y* tileSize , tileSize, tileSize);
        }

    }
    public void placeFood(){
        food.x = random.nextInt(boardWidth/tileSize);  //600/25 = 24
        food.y = random.nextInt(boardHeight/tileSize);

    }
    public boolean collision(Tile tile1, Tile tiles2){
      return tile1.x == tile2.x && tile1.y == tile2.y ;
    }

    public void move(){
      // for eat food
      if (collision(snakeHead, food)){
        snakeBody.add(new Tile(food.x , food.y));
        placeFood();
      }



        //Snake Head
        snakeHead.x += velocityx;
        snakeHead.y += velocityy;



    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }
   
    @Override
    public void keyPressed(KeyEvent e) {
      if(e.getKeyCode() == KeyEvent.VK_UP && velocityy != 1){
        velocityx = 0;
        velocityy = -1;

      }
      else if(e.getKeyCode() == KeyEvent.VK_DOWN && velocityy != -1){
        velocityx = 0;
        velocityy = 1 ;
      }
      else if(e.getKeyCode() == KeyEvent.VK_LEFT && velocityx !=1){
        velocityx = -1;
        velocityy = 0;
      }
      else if(e.getKeyCode() == KeyEvent.VK_RIGHT  && velocityx != -1){
        velocityx =1 ;
        velocityy = 0;
      }
    }
  

    //do not need
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}


    
}
