public class EssaiSegment {
    public static void main(String[] args) {
        int e1 = Integer.parseInt(args[0]);
        int e2 = Integer.parseInt(args[1]);
        int p = Integer.parseInt(args[2]);

        Segment s = new Segment(e1, e2);

        System.out.println(s.toString());
        System.out.println("Longueur: " + s.longueur());

        if (s.pointAppartient(p)) {
            System.out.println("Le point " + p + " appartient au segment");
        } else {
            System.out.println("Le point " + p + " n'appartient pas au segment");
        }
    }
}