import java.awt.Rectangle;

public class Scissors {
    public String name;
    public int xpos;
    public int ypos;
    public int dx;
    public int dy;
    public int width;
    public int height;
    public boolean isAlive;
    public Rectangle hitbox;
    public boolean iscrashing;

    public Scissors(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = (int)(Math.random() * 10. + 1.);
        dy = (int)(Math.random() * (double)10 + (double)1);
        width = 50;
        height = 50;
        isAlive = true;
        hitbox = new Rectangle(xpos, ypos, width, height);
        iscrashing = false;
    }

    public void moveS() {
        TeliportWall();
        xpos += dx;
        ypos += dy;
        System.out.println(xpos);
        System.out.println(ypos);
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void TeliportWall() {
        if (xpos > 1000 - width) {
            //teleport to a random wall
        }

        if (xpos < 0) {

        }

        if (ypos > 700 - height) {

        }

        if (ypos < 0) {

        }

    }
}


