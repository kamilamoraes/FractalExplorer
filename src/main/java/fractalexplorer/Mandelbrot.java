package fractalexplorer;

public class Mandelbrot {

    private int maxIterations = 100;

    public int calculateIterations(ComplexNumber c) {
        ComplexNumber z = new ComplexNumber(0, 0);

        int iterations = 0;

        while (z.modulus() <= 2 && iterations < maxIterations) {
            z = z.square().add(c);
            iterations++;
        }

        return iterations;
    }

    public void setMaxIterations(int maxIterations) {
    if (maxIterations > 0) {
        this.maxIterations = maxIterations;
        }
    }

    public int getMaxIterations() {
        return maxIterations;
    }
}