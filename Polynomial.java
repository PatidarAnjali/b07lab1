/* 

Develop class Polynomial as follows:

    i. It has one field representing the coefficients of the polynomial using an array of
        double. A polynomial is assumed to have the form 𝑎_0 + 𝑎_1𝑥^1 + ⋯ + 𝑎_(n-1)𝑥^(n-1)".
        For example, the polynomial 6 − 2𝑥 + 5𝑥^3 would be represented using the
        array [6, -2, 0, 5]

    ii. It has a no-argument constructor that sets the polynomial to zero (i.e. the
        corresponding array would be [0])

    iii. It has a constructor that takes an array of double as an argument and sets the
        coefficients accordingly

    iv. It has a method named add that takes one argument of type Polynomial and
        returns the polynomial resulting from adding the calling object and the argument

    v. It has a method named evaluate that takes one argument of type double
        representing a value of x and evaluates the polynomial accordingly. For example,
        if the polynomial is 6 − 2𝑥 + 5𝑥^2 and evaluate(-1) is invoked, the result should
        be 3.

    vi. It has a method named hasRoot that takes one argument of type double and
        determines whether this value is a root of the polynomial or not. Note that a root
        is a value of x for which the polynomial evaluates to zero.  
        
*/

public class Polynomial {
    
    public double[] coefficients;

    // no-argument constructor
    public Polynomial(){
        coefficients = new double[1];
        coefficients[0] = 0;
    }

    // part (iii) 
    public Polynomial(double[] coeffs){
        coefficients = coeffs;
    }

    // add two polynomials (iv)
    public Polynomial add(Polynomial other){

        // find the bigger size
        int size;
        if(this.coefficients.length > other.coefficients.length){
            size = this.coefficients.length;
        } else {
            size = other.coefficients.length;
        }

        // create new array
        double[] answer = new double[size];

        // add coeffs position by position
        for(int i = 0; i < size; i++){
            double thisCoeff = 0.0;
            double otherCoeff = 0.0;

            // get coeff from this poly if it exists
            if(i < this.coefficients.length){
                thisCoeff = this.coefficients[i];
            }

            // get coeff from other poly if it exists
            if(i < other.coefficients.length){
                otherCoeff = other.coefficients[i];
            }

            answer[i] = thisCoeff + otherCoeff;
        }

        return new Polynomial(answer);
    }

    // evaliate polynomial at x (v)
    public double evaluate(double x){

        double result = 0.0;

        for(int i = 0; i < coefficients.length; i++){
            double xPower = 1;
            for(int j = 0; j < i; j++){
                xPower = xPower * x;
            }

            result = result + coefficients[i] * xPower;
        }

        return result;
    }

    // check if value is a root (makes poly = 0) (vi)
    public boolean hasRoot(double value){

        if(evaluate(value) == 0){
            return true;
        } else {
            return false;
        }

    }

}
