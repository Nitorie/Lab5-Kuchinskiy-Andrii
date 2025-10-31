import java.lang.*;
public class Main {
    public static void main(String[] args) {
        //№1.1
        final double a = 9.6;
        final double b = 8.2;
        final int c = 2;
        final double k = 0.7;

        double n = Math.log(a + Math.pow(c , 2));
        double m = Math.sin(c/b);
        double x = n + m;

        System.out.println(x);
        System.out.println("-----------------------");

        //№1.2
        double e;
        e = Math.pow(Math.E, -k*c);
        double top = c + Math.sqrt(c+a);
        double bottom = c - Math.sqrt(Math.abs(c-b));
        final double y = e * top/bottom;
        System.out.println(y);

        System.out.println("-----------------------");

        //№2
        double t = 2;
        double u =3;

        System.out.println(m(0.5, t , u));
        System.out.println(m(8, t , u));
        System.out.println(m(5, t , u));

    }

    public static double m (double x, double t, double u){
        if (x < 1) {
            return Math.sin(x + 1);
        } else if (x < 7) {
            return t * Math.pow(x, 2) + 2 * (u * x) - 4;
        }else if (x == 7) {
            return 1 / (t * x - u);
        }else {
            return 0;
        }
    }
}