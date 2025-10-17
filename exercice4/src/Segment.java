public class Segment {
    private int extr1;
    private int extr2;

    public Segment(int e1, int e2) {
        extr1 = e1;
        extr2 = e2;
    }

    public int getExtr1() {
        return extr1;
    }

    public int getExtr2() {
        return extr2;
    }

    public void setExtr1(int e) {
        extr1 = e;
    }

    public void setExtr2(int e) {
        extr2 = e;
    }

    public int longueur() {
        if (extr1 < extr2) {
            return extr2 - extr1;
        } else {
            return extr1 - extr2;
        }
    }

    public boolean pointAppartient(int p) {
        if (extr1 < extr2) {
            return p >= extr1 && p <= extr2;
        } else {
            return p >= extr2 && p <= extr1;
        }
    }

    public String toString() {
        return "segment (" + extr1 + ", " + extr2 + ")";
    }
}