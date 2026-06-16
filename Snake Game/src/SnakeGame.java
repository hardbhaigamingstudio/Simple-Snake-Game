// 7_SnakeGame.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SnakeGame extends JPanel implements ActionListener {
    private Timer timer;
    private ArrayList<Point> snake;
    private Point food;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R';
    
    public SnakeGame() {
        snake = new ArrayList<>();
        snake.add(new Point(5, 5));
        spawnFood();
        timer = new Timer(150, this);
        timer.start();
        setPreferredSize(new Dimension(400, 400));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new DirectionListener());
        JFrame frame = new JFrame("🐍 Snake Game");
        frame.add(this);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!gameOver) {
            // Draw snake
            g.setColor(Color.GREEN);
            for (Point p : snake) g.fillRect(p.x * 20, p.y * 20, 20, 20);
            
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(food.x * 20, food.y * 20, 20, 20);
            
            // Score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 25);
        } else {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over! Score: " + score, 50, 200);
        }
    }
    
    public void actionPerformed(ActionEvent e) {
        moveSnake();
        repaint();
    }
    
    private void moveSnake() {
        Point head = snake.get(0);
        Point newHead = new Point(head);
        
        switch (direction) {
            case 'U': newHead.y--; break;
            case 'D': newHead.y++; break;
            case 'L': newHead.x--; break;
            case 'R': newHead.x++; break;
        }
        
        // Check collision
        if (newHead.x < 0 || newHead.x >= 20 || newHead.y < 0 || newHead.y >= 20 ||
            snake.contains(newHead)) {
            gameOver = true;
            return;
        }
        
        snake.add(0, newHead);
        
        // Check food
        if (newHead.equals(food)) {
            score += 10;
            spawnFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }
    
    private void spawnFood() {
        food = new Point((int)(Math.random() * 20), (int)(Math.random() * 20));
        if (snake.contains(food)) spawnFood();
    }
    
    class DirectionListener extends KeyAdapter {
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP: if (direction != 'D') direction = 'U'; break;
                case KeyEvent.VK_DOWN: if (direction != 'U') direction = 'D'; break;
                case KeyEvent.VK_LEFT: if (direction != 'R') direction = 'L'; break;
                case KeyEvent.VK_RIGHT: if (direction != 'L') direction = 'R'; break;
            }
        }
    }
    
    public static void main(String[] args) { new SnakeGame(); }
}