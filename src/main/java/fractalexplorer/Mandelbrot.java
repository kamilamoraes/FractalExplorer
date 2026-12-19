package fractalexplorer;

public class Mandelbrot {

    private static final int MAX_ITERATIONS = 100;

    public int calculateIterations(ComplexNumber c) {
        ComplexNumber z = new ComplexNumber(0, 0);

        int iterations = 0;

        while (z.modulus() <= 2 && iterations < MAX_ITERATIONS) {
            z = z.square().add(c);
            iterations++;
        }

        return iterations;
    }
}