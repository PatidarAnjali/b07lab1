import java.io.*;

public class Driver {

    public static void main(String[] args) {

        Polynomial p = new Polynomial();
        System.out.println(p.evaluate(3));

        double[] c1 = {6, 4, 5, 5};
        int[] e1 = {6, 4, 5, 3};
        Polynomial p1 = new Polynomial(c1, e1);

        // test: evaluate
        System.out.println(p1.evaluate(4));
        if(p1.hasRoot(-1)) {
            System.out.println("-1 is a root of p1");
        }
        if(p1.hasRoot(4)) {
            System.out.println("4 is a root of p1");
        }

        // test: add
        Polynomial s1 = p1.add(p);
        System.out.println(s1.evaluate(4));

        Polynomial s2 = p1.add(p1);
        System.out.println(s2.evaluate(-0.79482));

        double[] c2 = {-6, -4, -5, -5};
        int[] e2 = {6, 4, 5, 3};
        Polynomial s3 = p1.add(new Polynomial(c2, e2));
        System.out.println(s3.evaluate(-0.79482));

        // add tests
        Polynomial a1 = new Polynomial(new double[]{5, -2, 7}, new int[]{3, 1, 0});
        Polynomial a2 = new Polynomial(new double[]{-5, 2, -7}, new int[]{3, 1, 0});
        Polynomial result1 = a1.add(a2);
        printRes(result1); // expect nothing

        // no like terms
        Polynomial a3 = new Polynomial(new double[]{4, 2}, new int[]{6, 4});
        Polynomial a4 = new Polynomial(new double[]{3, -9}, new int[]{5, 0});
        Polynomial result2 = a3.add(a4);
        printRes(result2); // 4x^6 + 3x^5 + 2x^4 - 9

        Polynomial a5 = new Polynomial(new double[]{1, -3}, new int[]{4, 2});
        Polynomial a6 = new Polynomial(new double[]{-1, 5, -1}, new int[]{4, 1, 0});
        Polynomial result3 = a5.add(a6);
        printRes(result3); // -3x^2 + 5x - 1

        // multiply tests
        Polynomial pro1 = new Polynomial(new double[]{2, 3}, new int[]{1, 0});
        Polynomial pro2 = new Polynomial(new double[]{1, 4}, new int[]{1, 0});
        Polynomial prod1 = pro1.multiply(pro2);
        printRes(prod1);

        // ex 2: (x^2 + 2x + 1)(x + 1)
        Polynomial p3 = new Polynomial(new double[]{1, 2, 1}, new int[]{2, 1, 0});
        Polynomial p4 = new Polynomial(new double[]{1, 1}, new int[]{1, 0});
        Polynomial prod2 = p3.multiply(p4);
        printRes(prod2); // x^3 + 3x^2 + 3x + 1

        // ex 3: (x^3 + 2x)(3x^2 + 1)
        Polynomial p5 = new Polynomial(new double[]{1, 2}, new int[]{3, 1});
        Polynomial p6 = new Polynomial(new double[]{3, 1}, new int[]{2, 0});
        Polynomial prod3 = p5.multiply(p6);
        printRes(prod3); // 3x^5 + 7x^3 + 2x

        // ex 4: (x^2 + 1)(x^2 - 1)
        Polynomial p7 = new Polynomial(new double[]{1, 1}, new int[]{2, 0});
        Polynomial p8 = new Polynomial(new double[]{1, -1}, new int[]{2, 0});
        Polynomial prod4 = p7.multiply(p8);
        printRes(prod4); // x^4 - 1

        // ex 5: (x^2 + 1)(1)
        Polynomial p9 = new Polynomial(new double[]{1, 1}, new int[]{2, 0});
        Polynomial p10 = new Polynomial(new double[]{1}, new int[]{0});
        Polynomial prod5 = p9.multiply(p10);
        printRes(prod5); // x^2 + 1

        // ex 6: (3x^4 - 2x^3 + 5x - 7)(4x^3 + x^2 - 6x + 2)
        Polynomial pA = new Polynomial(new double[]{3, -2, 5, -7}, new int[]{4, 3, 1, 0});
        Polynomial pB = new Polynomial(new double[]{4, 1, -6, 2}, new int[]{3, 2, 1, 0});
        Polynomial prod = pA.multiply(pB);
        printRes(prod); // 12x^7 - 5x^6 - 20x^5 + 38x^4 - 27x^3 - 37x^2 + 52x - 14

        // test file constructor
        File f = new File("sample.txt");
        Polynomial fileP = new Polynomial(f);
        printRes(fileP);

        // save prod to file
        prod.saveToFile("sample.txt");

        // re-read the poly saved
        File f2 = new File("sample.txt");
        Polynomial fileP2 = new Polynomial(f2);
        printRes(fileP2);
    }

    // helper fn to print poly
    public static void printRes(Polynomial p) {
        for(int i=0; i<p.coefficients.length; i++) {
            System.out.print(p.coefficients[i] + "x^" + p.exponents[i] + " + ");
        }
        System.out.println();
    }
}
