import java.awt.*;

public class Rock {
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

    public Rock(int pXpos, int pYpos) {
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

    public void moveR() {
        SpawnWall();
        xpos = xpos+ dx;
        ypos = ypos+ dy;
        System.out.println(xpos);
        System.out.println(ypos);
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void SpawnWall() {
        if (xpos > 1000 - width) {
            xpos = 0;
        }

        if (xpos < 0) {
            xpos = 1000 - width;
        }

        if (ypos > 700 - height) {
            ypos = 0;
        }

        if (ypos < 0) {
            ypos = 700 - height;
        }

    }
}

