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

    public int numRock = (int)(Math.random() * (double)6 + (double)1);
    public int numPaper = (int)(Math.random() * (double)6 + (double)1);
    public int numScis = (int)(Math.random() * (double)6 + (double)1);

    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();
        (new Thread(ex)).start();
    }

    public BasicGameApp() {
        setUpGraphics();
        scisspic = Toolkit.getDefaultToolkit().getImage("scis.png");
        background = Toolkit.getDefaultToolkit().getImage("Background.png");
        asterpic = Toolkit.getDefaultToolkit().getImage("aster.png");
        paperpic = Toolkit.getDefaultToolkit().getImage("Paper.png");
        rock1 = new Rock((int)(Math.random() * (double)900.0F + (double)1.0F), (int)(Math.random() * (double)600.0F + (double)1.0F));
        if (numRock == 2) {
            rock2 = new Rock( 2000,2000);
            rock3 = new Rock( 2000,2000);
            rock4 = new Rock( 2000,2000);
            rock5 = new Rock( 2000,2000);
            rock6 = new Rock( 2000,2000);
        }
        if (numRock == 3) {
            rock3 = new Rock( 2000,2000);
            rock4 = new Rock( 2000,2000);
            rock5 = new Rock( 2000,2000);
            rock6 = new Rock( 2000,2000);

        }
        if (numRock == 4) {
            rock4 = new Rock( 2000,2000);
            rock5 = new Rock( 2000,2000);
            rock6 = new Rock( 2000,2000);
        }
        if (numRock == 5) {
            rock5 = new Rock( 2000,2000);
            rock6 = new Rock( 2000,2000);
        }
        if (numRock == 6) {
            rock6 = new Rock( 2000,2000);
        }


        paper1 = new Paper((int)(Math.random() * (double)900.0 + (double)1.0), (int)(Math.random() * (double)600.0 + (double)1.0));
        if (numPaper == 2) {
            paper2 = new Paper( 2000,2000);
            paper3 = new Paper( 2000,2000);
            paper4 = new Paper( 2000,2000);
            paper5 = new Paper( 2000,2000);
            paper6 = new Paper( 2000,2000);
        }
        if (numPaper == 3) {
            paper2 = new Paper((int)(Math.random() * (double)900.0 + (double)1.0), (int)(Math.random() * (double)600.0 + (double)1.0));
            paper3 = new Paper( 2000,2000);
            paper4 = new Paper( 2000,2000);
            paper5 = new Paper( 2000,2000);
            paper6 = new Paper( 2000,2000);
        }
        if (numPaper == 4) {
            paper4 = new Paper( 2000,2000);
            paper5 = new Paper( 2000,2000);
            paper6 = new Paper( 2000,2000);
        }
        if (numPaper == 5) {
            paper5 = new Paper( 2000,2000);
            paper6 = new Paper( 2000,2000);
        }
        if (numPaper == 6) {
            paper6 = new Paper( 2000,2000);
        }


    }

    public void run() {
        while(true) {
            moveThings();
            render();
            pause(20);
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
        frame = new JFrame("Application Template");
        panel = (JPanel)frame.getContentPane();
        panel.setPreferredSize(new Dimension(1000, 700));
        panel.setLayout((LayoutManager)null);
        canvas = new Canvas();
        canvas.setBounds(0, 0, 1000, 700);
        canvas.setIgnoreRepaint(true);
        panel.add(canvas);
        frame.setDefaultCloseOperation(3);
        frame.pack();
        frame.setResizable(false);
        frame.setVisible(true);
        canvas.createBufferStrategy(2);
        bufferStrategy =canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

    private void render() {
        Graphics2D g = (Graphics2D)bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, 1000, 700);
        g.drawImage(background, 0, 0, 1000, 700, null);
        g.drawImage(asterpic, rock1.xpos, rock1.ypos, rock1.width, rock1.height, null);
        g.drawImage(asterpic, rock2.xpos, rock2.ypos, rock2.width, rock2.height, null);
        g.drawImage(asterpic, rock3.xpos, rock3.ypos, rock3.width, rock3.height, null);
        g.drawImage(asterpic, rock4.xpos, rock4.ypos, rock4.width, rock4.height, null);
        g.drawImage(asterpic, rock5.xpos, rock5.ypos, rock5.width, rock5.height, null);
        g.drawImage(asterpic, rock6.xpos, rock6.ypos, rock6.width, rock6.height, null);




        g.dispose();
        bufferStrategy.show();
    }
    public void itemspawn(){
    if (numRock == 2) {
        rock2.isAlive=false;
        rock3.isAlive=false;
        rock4.isAlive=false;
        rock5.isAlive=false;
        rock6.isAlive=false;

    }
    if (numRock == 3) {
        rock3.isAlive=false;
        rock4.isAlive=false;
        rock5.isAlive=false;
        rock6.isAlive=false;
    }
    if (numRock == 4) {
        rock4.isAlive=false;
        rock5.isAlive=false;
        rock6.isAlive=false;
        }
    if (numRock == 5) {
        rock5.isAlive=false;
        rock6.isAlive=false;
        }
    if (numRock == 6) {
        rock6.isAlive=false;
        }
        if (numScis == 2) {
            scis2.isAlive=false;
            scis3.isAlive=false;
            scis4.isAlive=false;
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (numScis == 3) {
            scis3.isAlive=false;
            scis4.isAlive=false;
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (numScis == 4) {
            scis4.isAlive=false;
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (numScis == 5) {
            scis5.isAlive=false;
            scis6.isAlive=false;
        }
        if (numScis == 6) {
            scis6.isAlive=false;
        }
        if (numPaper == 2) {
            paper2.isAlive=false;
            paper3.isAlive=false;
            paper4.isAlive=false;
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (numPaper == 3) {
            paper3.isAlive=false;
            paper4.isAlive=false;
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (numPaper == 4) {
            paper4.isAlive=false;
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (numPaper == 5) {
            paper5.isAlive=false;
            paper6.isAlive=false;
        }
        if (numPaper == 6) {
            paper6.isAlive=false;
        }
        }//end of items spawn




}

