package fractalexplorer;

public class MandelbrotTest {

    public static void main(String[] args) {

        Mandelbrot mandelbrot = new Mandelbrot();

        mandelbrot.setMaxIterations(200);

        System.out.println("Test 4: " +
            mandelbrot.calculateIterations(new ComplexNumber(0, 0)));

        System.out.println("Test 1: " +
            mandelbrot.calculateIterations(new ComplexNumber(0, 0)));

        System.out.println("Test 2: " +
            mandelbrot.calculateIterations(new ComplexNumber(2, 0)));

        System.out.println("Test 3: " +
            mandelbrot.calculateIterations(new ComplexNumber(1, 1)));
    }
}