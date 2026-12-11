import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.LayoutManager;
import java.awt.Toolkit;
import java.awt.image.BufferStrategy;
import java.awt.image.ImageObserver;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class BasicGameApp implements Runnable {
    final int WIDTH = 1000;
    final int HEIGHT = 700;
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    public Image background;
    public Image scisspic;
    public Image paperpic;
    public Image asterpic;


    public Paper paper1;
    public Paper paper2;
    public Paper paper3;
    public Paper paper4;
    public Paper paper5;
    public Paper paper6;

    public Rock rock1;
    public Rock rock2;
    public Rock rock3;
    public Rock rock4;
    public Rock rock5;
    public Rock rock6;

    public Scissors scis1;
    public Scissors scis2;
    public Scissors scis3;
    public Scissors scis4;
    public Scissors scis5;
    public Scissors scis6;

    public int numRock = (int)(Math.random() * (double)6.0F + (double)1.0F);
    public int numPaper = (int)(Math.random() * (double)6.0F + (double)1.0F);
    public int numScis = (int)(Math.random() * (double)6.0F + (double)1.0F);

    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();
        (new Thread(ex)).start();
    }

    public BasicGameApp() {
        this.setUpGraphics();
        this.scisspic = Toolkit.getDefaultToolkit().getImage("scis.png");
        this.background = Toolkit.getDefaultToolkit().getImage("Background.png");
        this.asterpic = Toolkit.getDefaultToolkit().getImage("aster.png");
        this.paperpic = Toolkit.getDefaultToolkit().getImage("Paper.png");
        this.rock1 = new Rock((int)(Math.random() * (double)900.0F + (double)1.0F), (int)(Math.random() * (double)600.0F + (double)1.0F));
        if (this.numRock == 2) {
            this.rock2 = new Rock( 2000,2000);
            this.rock3 = new Rock( 2000,2000);
            this.rock4 = new Rock( 2000,2000);
            this.rock5 = new Rock( 2000,2000);
            this.rock6 = new Rock( 2000,2000);
        }
        if (this.numRock == 3) {
            this.rock3 = new Rock( 2000,2000);
            this.rock4 = new Rock( 2000,2000);
            this.rock5 = new Rock( 2000,2000);
            this.rock6 = new Rock( 2000,2000);

        }
        if (this.numRock == 4) {
            this.rock4 = new Rock( 2000,2000);
            this.rock5 = new Rock( 2000,2000);
            this.rock6 = new Rock( 2000,2000);
        }
        if (this.numRock == 5) {
            this.rock5 = new Rock( 2000,2000);
            this.rock6 = new Rock( 2000,2000);
        }
        if (this.numRock == 6) {
            this.rock6 = new Rock( 2000,2000);
        }


        this.paper1 = new Paper((int)(Math.random() * (double)900.0F + (double)1.0F), (int)(Math.random() * (double)600.0F + (double)1.0F));
        if (this.numPaper == 2) {
            this.paper2 = new Paper( 2000,2000);
            this.paper3 = new Paper( 2000,2000);
            this.paper4 = new Paper( 2000,2000);
            this.paper5 = new Paper( 2000,2000);
            this.paper6 = new Paper( 2000,2000);
        }
        if (this.numPaper == 3) {
            this.paper3 = new Paper( 2000,2000);
            this.paper4 = new Paper( 2000,2000);
            this.paper5 = new Paper( 2000,2000);
            this.paper6 = new Paper( 2000,2000);
        }
        if (this.numPaper == 4) {
            this.paper4 = new Paper( 2000,2000);
            this.paper5 = new Paper( 2000,2000);
            this.paper6 = new Paper( 2000,2000);
        }
        if (this.numPaper == 5) {
            this.paper5 = new Paper( 2000,2000);
            this.paper6 = new Paper( 2000,2000);
        }
        if (this.numPaper == 6) {
            this.paper6 = new Paper( 2000,2000);
        }


    }

    public void run() {
        while(true) {
            this.moveThings();
            this.render();
            this.pause(20);
        }
    }

    public void moveThings() {
        paper1.moveP();
        paper2.moveP();
        paper3.moveP();
        paper4.moveP();
        paper5.moveP();
        paper6.moveP();

        rock1.moveR();
        rock2.moveR();
        rock3.moveR();
        rock4.moveR();
        rock5.moveR();
        rock6.moveR();

        scis1.moveS();
        scis2.moveS();
        scis3.moveS();
        scis4.moveS();
        scis5.moveS();
        scis6.moveS();


    }


    public void pause(int time) {
        try {
            Thread.sleep((long)time);
        } catch (InterruptedException var3) {
        }

    }

    private void setUpGraphics() {
        this.frame = new JFrame("Application Template");
        this.panel = (JPanel)this.frame.getContentPane();
        this.panel.setPreferredSize(new Dimension(1000, 700));
        this.panel.setLayout((LayoutManager)null);
        this.canvas = new Canvas();
        this.canvas.setBounds(0, 0, 1000, 700);
        this.canvas.setIgnoreRepaint(true);
        this.panel.add(this.canvas);
        this.frame.setDefaultCloseOperation(3);
        this.frame.pack();
        this.frame.setResizable(false);
        this.frame.setVisible(true);
        this.canvas.createBufferStrategy(2);
        this.bufferStrategy = this.canvas.getBufferStrategy();
        this.canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

    private void render() {
        Graphics2D g = (Graphics2D)this.bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, 1000, 700);
        g.drawImage(this.background, 0, 0, 1000, 700, (ImageObserver)null);
        g.drawImage(this.asterpic, this.rock1.xpos, this.rock1.ypos, this.rock1.width, this.rock1.height, (ImageObserver)null);
        g.drawImage(this.asterpic, this.rock2.xpos, this.rock2.ypos, this.rock2.width, this.rock2.height, (ImageObserver)null);
        g.drawImage(this.asterpic, this.rock3.xpos, this.rock3.ypos, this.rock3.width, this.rock3.height, (ImageObserver)null);
        g.drawImage(this.asterpic, this.rock4.xpos, this.rock4.ypos, this.rock4.width, this.rock4.height, (ImageObserver)null);
        g.drawImage(this.asterpic, this.rock5.xpos, this.rock5.ypos, this.rock5.width, this.rock5.height, (ImageObserver)null);
        g.drawImage(this.asterpic, this.rock6.xpos, this.rock6.ypos, this.rock6.width, this.rock6.height, (ImageObserver)null);


        g.dispose();
        this.bufferStrategy.show();
    }
    public void itemspawn(){
    if (this.numRock == 2) {
        rock2.isAlive=false;
        rock3.isAlive=false;
        rock4.isAlive=false;
        rock5.isAlive=false;
        rock6.isAlive=false;

    }
    if (this.numRock == 3) {
        rock3.isAlive=false;
        rock4.isAlive=false;
        rock5.isAlive=false;
        rock6.isAlive=false;
    }
    if (this.numRock == 4) {
        rock4.isAlive=false;
        rock5.isAlive=false;
        rock6.isAlive=false;
        }
    if (this.numRock == 5) {
        rock5.isAlive=false;
        rock6.isAlive=false;
        }
    if (this.numRock == 6) {
        rock6.isAlive=false;
        }
        if (this.numScis == 2) {
            scis2.isAlive=false;
            scis3.isAlive=false;
            scis4.isAlive=false;
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (this.numScis == 3) {
            scis3.isAlive=false;
            scis4.isAlive=false;
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (this.numScis == 4) {
            scis4.isAlive=false;
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (this.numScis == 5) {
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (this.numScis == 6) {
            scis6.isAlive=false;
        }
        if (this.numPaper == 2) {
            paper2.isAlive=false;
            paper3.isAlive=false;
            paper4.isAlive=false;
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (this.numPaper == 3) {
            paper3.isAlive=false;
            paper4.isAlive=false;
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (this.numPaper == 4) {
            paper4.isAlive=false;
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (this.numPaper == 5) {
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (this.numPaper == 6) {
            paper6.isAlive=false;
        }
        }//end of items spawn




}

