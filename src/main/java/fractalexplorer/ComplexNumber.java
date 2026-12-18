package fractalexplorer;

public class ComplexNumber {

    private double real;
    private double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    public ComplexNumber add(ComplexNumber other) {
        double newReal = this.real + other.real;
        double newImaginary = this.imaginary + other.imaginary;

        return new ComplexNumber(newReal, newImaginary);

    }

    public ComplexNumber subtract(ComplexNumber other) {
        double newReal = this.real - other.real;
        double newImaginary = this.imaginary - other.imaginary;

        return new ComplexNumber(newReal, newImaginary);

    }

    public ComplexNumber multiply(ComplexNumber other) {
        double newReal = this.real * other.real
            - this.imaginary * other.imaginary;

        double newImaginary = this.real * other.imaginary
            + this.imaginary * other.real;

        return new ComplexNumber(newReal, newImaginary);

    }

    public double modulus() {
        return Math.sqrt(real * real + imaginary * imaginary);

    }

    public ComplexNumber square() {
        double newReal = real * real - imaginary * imaginary;
        double newImaginary = 2 * real * imaginary;

        return new ComplexNumber(newReal, newImaginary);
    }

}
