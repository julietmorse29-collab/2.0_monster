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
        this.xpos = pXpos;
        this.ypos = pYpos;
        this.dx = (int)(Math.random() * (double)10.0F + (double)1.0F);
        this.dy = (int)(Math.random() * (double)10.0F + (double)1.0F);
        this.width = 50;
        this.height = 50;
        this.isAlive = true;
        this.hitbox = new Rectangle(this.xpos, this.ypos, this.width, this.height);
        this.iscrashing = false;
    }

    public void moveP() {
        BounceWall();
        xpos += dx;
        ypos += dy;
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

        if (ypos > 700 - this.height) {
            dy=-dy;
        }

        if (ypos < 0) {
           dy=-dy;
        }

    }
}


