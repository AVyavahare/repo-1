package utility;

public class Date {
    private int dd;
    private int mm;
    private int yy;

    public Date() {
        this.dd = 0;
        this.mm = 0;
        this.yy = 0;
    }

    public Date(int d, int m, int y) {
        this.dd = d;
        this.mm = m;
        this.yy = y;
    }

    public String display() {
        return String.format("%02d/%02d/%04d", dd, mm, yy);
    }
}
