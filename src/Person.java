//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.Random;

public class Person {
    protected int x;
    protected int y;
    private String image;
    private int live;
    Random r;

    Person(int sizeBoard) {
        this.image = "\ud83e\uddd9\u200d";
        this.live = 3;
        this.r = new Random();
        this.y = sizeBoard;
        int n = this.r.nextInt(sizeBoard);
        this.x = n == 0 ? 1 : n;
    }

    Person(int x, int y) {
        this.image = "\ud83e\uddd9\u200d";
        this.live = 3;
        this.r = new Random();
        this.x = x;
        this.y = y;
    }

    Person() {
        this(1, 1);
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getLive() {
        return this.live;
    }

    public String getImage() {
        return this.image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public boolean moveCorrect(int x, int y) {
        return this.x == x && Math.abs(this.y - y) == 1 || this.y == y && Math.abs(this.x - x) == 1;
    }

    void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void downLive() {
        --this.live;
    }
}
