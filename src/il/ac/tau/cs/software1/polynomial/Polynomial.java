package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays
	// only.

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coefficients = new double[] { 0.0 };
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		this.coefficients = Arrays.copyOf(coefficients, coefficients.length);

	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		int len = this.coefficients.length;
		int deg = len - 1;
		for (int i = len - 1; i >= 0; i--) {
			if (this.coefficients[i] == 0)
				return deg;
			deg--;
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		int deg = getDegree();
		if (n > deg)
			return 0.0;
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		int len = this.coefficients.length;
		if (n > len)
			this.coefficients = Arrays.copyOf(this.coefficients, n + 1);
		this.coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		double[] newCoeff = Arrays.copyOf(this.coefficients, Math.max(getDegree(), polynomial.getDegree())+1);
		for(int i = 0; i < newCoeff.length; i++){
			newCoeff[i] = this.coefficients[i] + polynomial.coefficients[i];
		}
		Polynomial newPolynomial = new Polynomial(newCoeff);
		return newPolynomial;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		double[] coefficients = Arrays.copyOf(this.coefficients, getDegree() + 1);
		for (int i = 0; i < coefficients.length; i++)
			coefficients[i] = a * coefficients[i];
		Polynomial polynomial = new Polynomial(coefficients);
		return polynomial;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double sum = 0.0;
		int deg = getDegree();
		for(int i = 0; i <= deg; i++)
			sum += this.coefficients[i] * Math.pow(x, i);
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		double[] newCoef = Arrays.copyOfRange(this.coefficients, 1, getDegree());
		for(int i = 0; i < getDegree() + 1; i++)
			newCoef[i] *= i + 1;
		Polynomial polynomial = new Polynomial(newCoef);
		return polynomial;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial first = getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		double first_val = first.computePolynomial(x);
		double second_val = second.computePolynomial(x);
		if ((first_val == 0) && (second_val != 0))
			return true;
		return false;
	}
}
