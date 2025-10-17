
public class Main {
    public static void main(String[] args) {
        Compteur c1, c2, c3;
        c1 = new Compteur(0);
        c1.increment();
        c2 = new Compteur(1);
        c3 = c1;

        if (c1 == c3) {
            System.out.println("c1 et c3 sont egaux");
        } else {
            System.out.println("c1 et c3 ne sont pas egaux");
        }

        if (c1.value() == c2.value()) {
            System.out.println("c1 et c2 ont même valeur");
        } else {
            System.out.println("c1 et c2 n'ont pas la même valeur");
        }

        if (c1 == c2) {
            System.out.println("c1 et c2 sont egaux");
        } else {
            System.out.println("c1 et c2 ne sont pas egaux");
        }

        if (c1.value() == c1.increment().value()) {
            System.out.println("c1 et c1 incremente ont même valeur");
        } else {
            System.out.println("c1 et c1 incremente n'ont pas la même valeur");
        }
    }
}
