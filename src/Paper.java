import java.awt.Rectangle;

public class Paper {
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

    public Paper(int pXpos, int pYpos) {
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

    public void moveP() {
        BounceWall();
        xpos = xpos + dx;
        ypos = ypos + dy;
        System.out.println(xpos);
        System.out.println(ypos);
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void BounceWall() {
        if (xpos > 1000 - width) {
            dx=-dx;
        }

        if (xpos < 0) {
            dx=-dx;
        }

        if (ypos > 700 - height) {
            dy=-dy;
        }

        if (ypos < 0) {
           dy=-dy;
        }

    }
}


