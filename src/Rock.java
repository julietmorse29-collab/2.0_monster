import java.awt.*;

import java.awt.Rectangle;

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

        public void moveR() {
            SpawnWall();
            xpos += dx;
            this.ypos += this.dy;
            System.out.println(this.xpos);
            System.out.println(this.ypos);
            this.hitbox = new Rectangle(this.xpos, this.ypos, this.width, this.height);
        }

        public void SpawnWall() {
            if (this.xpos > 1000 - this.width) {
                this.xpos = 0;
            }

            if (this.xpos < 0) {
                this.xpos = 1000 - this.width;
            }

            if (this.ypos > 700 - this.height) {
                this.ypos = 0;
            }

            if (this.ypos < 0) {
                this.ypos = 700 - this.height;
            }

        }
    }

