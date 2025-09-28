import java.util.*;
import java.io.*;

public class Polynomial {

    public double[] coefficients;
    public int[] exponents;

    // no-argument constructor
    public Polynomial() {
        this.coefficients = new double[] { 0 };
        this.exponents = new int[] { 0 };
    }

    // constructor w/ coefficients adn exponents arrays
    public Polynomial(double[] coeffs, int[] exps) {

        // arrays must hv the same length
        if (coeffs.length != exps.length) {
            System.out.println("Arrays must have the same length");

            // set to default
            this.coefficients = new double[] { 0 };
            this.exponents = new int[] { 0 };

            return;
        }

        this.coefficients = new double[coeffs.length];
        this.exponents = new int[exps.length];

        // copy each eleement from input arrays to our arrays
        for (int i = 0; i < coeffs.length; i++) {
            this.coefficients[i] = coeffs[i];
            this.exponents[i] = exps[i];
        }
    }

    // file constructor (d) - reads polynomial from file
    public Polynomial(File file) {
        Scanner scanner = null; // will be used to read file

        try {
            scanner = new Scanner(file); // open file for reading
            String line = scanner.nextLine().trim(); // read 1st line and remove spaces

            if (line == null || line.length() == 0) {
                // if line is empy / null, create polynomial 0
                this.coefficients = new double[] { 0 };
                this.exponents = new int[] { 0 };
                return;
            }

            // parse the string to get teh coeff and exps
            parseFromString(line);

        } catch (Exception e) { // if anything goes wrong, print errir and craete poly 0

            System.out.println("Error reading file");
            this.coefficients = new double[] { 0 };
            this.exponents = new int[] { 0 };

        } finally {

            if (scanner != null) {
                scanner.close();
            }

        }
    }

    // helper method to parse poly string
    private void parseFromString(String polynomial) {

        // add "+" at start if it doesn't start w/ "-"
        if (!polynomial.startsWith("-")) {
            polynomial = "+" + polynomial;
        }

        // split string at + & -, but keep the signs
        // "?=": look ahead (split b4 +/- but don't remove)
        // so we get: ["+5", "-3x2", "+7x8"]
        String[] terms = polynomial.split("(?=[+-])");

        // count terms (skip empty strings)
        int termCount = 0;
        for (int i = 0; i < terms.length; i++) {
            if (!terms[i].trim().isEmpty()) {
                termCount++;
            }
        }

        // create arrays to store our coeffs and exps
        this.coefficients = new double[termCount];
        this.exponents = new int[termCount];

        int index = 0; // tracker of where to put next term

        for (int i = 0; i < terms.length; i++) {

            String term = terms[i].trim();
            if (term.isEmpty()) { // skip empty terms
                continue;
            }

            double coeff;
            int exp;

            if (!term.contains("x")) {
                coeff = Double.parseDouble(term); // convert string to number
                exp = 0;
            } else {
                String[] parts = term.split("x");

                // parse coeff: part b4 'x'
                if (parts[0].equals("+") || parts[0].equals("")) {
                    coeff = 1.0; // if we have "+x"
                } else if (parts[0].equals("-")) {
                    coeff = -1.0; // if we hv "-x"
                } else {
                    coeff = Double.parseDouble(parts[0]); // convert to num
                }

                // parse exponent
                if (parts.length == 1 || parts[1].equals("")) {
                    exp = 1;
                } else {
                    exp = Integer.parseInt(parts[1]); // convert to integer
                }
            }

            // store thus term in our arrays
            this.coefficients[index] = coeff;
            this.exponents[index] = exp;

            index++; // move to next positin for next term

        }

    }

    // add two polynomials (iv)
    public Polynomial add(Polynomial other) {

        // create temp arrays w/ max possible size
        // worst case: no terms combine, so we need space for all terms
        double[] tempCoeffs = new double[this.coefficients.length + other.coefficients.length];
        int[] tempExps = new int[this.coefficients.length + other.coefficients.length];
        int resultSize = 0; // tracker of hw many terms we acc hv

        // copy all terms from this poly
        for (int i = 0; i < this.coefficients.length; i++) {
            tempCoeffs[resultSize] = this.coefficients[i];
            tempExps[resultSize] = this.exponents[i];
            resultSize++;
        }

        // add terms from the other poly
        for (int i = 0; i < other.coefficients.length; i++) {

            // check ifwe alr hv a term w/ this exponet
            boolean found = false;

            // search thru term we alr have
            for (int j = 0; j < resultSize; j++) {

                if (tempExps[j] == other.exponents[i]) {
                    // add the coeffs together since we found a matching exponent
                    tempCoeffs[j] += other.coefficients[i];
                    found = true;
                    break;
                }

            }

            if (!found) { // add as a new term
                tempCoeffs[resultSize] = other.coefficients[i];
                tempExps[resultSize] = other.exponents[i];
                resultSize++;
            }
        }

        return createCleanPolynomial(tempCoeffs, tempExps, resultSize);

    }

    // helper method to clean up poly (remove 0s, sort by exponent)
    private Polynomial createCleanPolynomial(double[] coeffs, int[] exps, int size) {

        // count how many coeffs are not zero
        int nonZeroCount = 0;
        for (int i = 0; i < size; i++) {
            if (Math.abs(coeffs[i]) > 1e-10) { // (1e-10) to handle floathing point errors
                nonZeroCount++;
            }
        }

        // if all coeffs are 0, return poly 0
        if (nonZeroCount == 0) {
            return new Polynomial();
        }

        // create final arrays w/ only non-zero terms
        double[] finalCoeffs = new double[nonZeroCount];
        int[] finalExps = new int[nonZeroCount];

        // copy only non zero terms
        int index = 0;
        for (int i = 0; i < size; i++) {
            if (Math.abs(coeffs[i]) > 1e-10) {
                finalCoeffs[index] = coeffs[i];
                finalExps[index] = exps[i];
                index++;
            }
        }

        // sort terms by exponent using bubble sort
        // this to so that poly looks nice instead of random order
        for (int i = 0; i < finalCoeffs.length - 1; i++) {
            for (int j = 0; j < finalCoeffs.length - 1 - i; j++) { // FIXED: added "- i"

                // if courrent exponet > next exponent, swap them
                if (finalExps[j] > finalExps[j + 1]) {
                    int tempExp = finalExps[j];
                    finalExps[j] = finalExps[j + 1];
                    finalExps[j + 1] = tempExp;

                    double tempCoeff = finalCoeffs[j];
                    finalCoeffs[j] = finalCoeffs[j + 1];
                    finalCoeffs[j + 1] = tempCoeff;
                }

            }
        }

        return new Polynomial(finalCoeffs, finalExps);

    }

    // evaliate polynomial at x
    public double evaluate(double x) {

        double result = 0.0;

        for (int i = 0; i < coefficients.length; i++) {
            result += coefficients[i] * Math.pow(x, exponents[i]); // FIXED: += and *
        }

        return result;
    }

    // check if value is a root (makes poly = 0)
    public boolean hasRoot(double value) {

        return Math.abs(evaluate(value)) < 1e-10;

    }

    /*
     * Multiply method
     * E.g.: P(x) = 2x + 3 (coeff: [3, 2] and exp: [0, 1]) (sorted ig)
     * Q(x) = x^2 + 1 (coeff: [1, 1] and exp: [0, 2])
     * Then, P(x) * Q(x) = 2x^3 + 2x + 3x^2 + 3
     * So, coeffecients = [3, 2, 3, 2] & exponents = [3, 1, 2, 0]
     * We get: [3, 2, 3] w/ exponents: [0, 1, 2, 3]
     */
    public Polynomial multiply(Polynomial poly) { // parameter is "poly", not "other"

        // maximum possible number of terms in result
        // each term from first polynomial multiplies w/ each term from second

        int maxTerms = this.coefficients.length * poly.coefficients.length; // FIXED: spelling and variable name
        double[] tempCoeffs = new double[maxTerms];
        int[] tempExps = new int[maxTerms];
        int resultSize = 0;

        for (int i = 0; i < this.coefficients.length; i++) { // FIXED: spelling
            for (int j = 0; j < poly.coefficients.length; j++) { // FIXED: spelling and variable name

                // coeff1 * coeff2, exp1 + exp2
                double newCoeff = this.coefficients[i] * poly.coefficients[j]; // FIXED: spelling
                int newExp = this.exponents[i] + poly.exponents[j]; // FIXED: variable name

                // check if we alr have a term w/ this exponent
                boolean found = false;
                for (int k = 0; k < resultSize; k++) {
                    if (tempExps[k] == newExp) {
                        // found it, add em up
                        tempCoeffs[k] += newCoeff;
                        found = true;
                        break;
                    }
                }

                // if this is a new exp, addd it as a new term
                if (!found) {
                    tempCoeffs[resultSize] = newCoeff;
                    tempExps[resultSize] = newExp;
                    resultSize++;
                }
            }
        }

        return createCleanPolynomial(tempCoeffs, tempExps, resultSize);

    }

    // save the polynomial in textual format in the corresponding file
    public void saveToFile(String fileName) {

        // don't save if polynomial is empty
        if (coefficients.length == 0) {
            return;
        }

        FileWriter writer = null;

        try {
            writer = new FileWriter(fileName);
            writer.write(toFileFormat()); // write polynomial as string
        } catch (IOException e) {
            System.out.println("Error writing to file");
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.out.println("Error closing file");
                }
            }
        }
    }

    // convert polynomial to string format for saving to file
    private String toFileFormat() {

        // handle case of poly 0
        if (coefficients.length == 0 || (coefficients.length == 1 && coefficients[0] == 0)) {
            return "0";
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < coefficients.length; i++) {
            double coeff = coefficients[i];
            int exp = exponents[i];

            // skip zero coeffs
            if (Math.abs(coeff) < 1e-10) {
                continue;
            }

            // add "+" after positive terms (except first one)
            if (i > 0 && coeff > 0) {
                result.append("+");
            }

            // format term based on exponent value
            if (exp == 0) {
                result.append(coeff);
            } else if (coeff == 1.0) {
                if (exp == 1) {
                    result.append("x");
                } else {
                    result.append("x").append(exp);
                }
            } else if (coeff == -1.0) {
                result.append("-");
                if (exp == 1) {
                    result.append("x");
                } else {
                    result.append("x").append(exp);
                }
            } else {
                result.append(coeff);
                if (exp == 1) {
                    result.append("x");
                } else if (exp > 1) {
                    result.append("x").append(exp);
                }
            }
        }
        return result.toString();
    }

}