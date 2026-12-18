import java.util.Scanner;

public class taxCalculation{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double inc;
        double btx = 0;
        double c, ttx, nIncome;

        inc = sc.nextDouble();

        if (inc > 300000) {
            btx += Math.min(inc - 300000, 400000.0) * 0.05;
        }

        if (inc > 700000) {
            btx += Math.min(inc - 700000, 500000.0) * 0.10;
        }

        if (inc > 1200000) {
            btx += (inc - 1200000) * 0.15;
        }

        c = btx * 0.04;
        ttx = btx + c;
        nIncome = inc - ttx;

        System.out.printf("Base Tax :%.2f%n", btx);
        System.out.printf("Cess (4%%) :%.2f%n", c);
        System.out.printf("Total Tax :%.2f%n", ttx);
        System.out.printf("Net Take Home :%.2f%n", nIncome);

        sc.close();
    }
}

