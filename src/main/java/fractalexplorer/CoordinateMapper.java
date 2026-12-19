package fractalexplorer;

public class CoordinateMapper {

    private double minReal = -2.0;
    private double maxReal = 1.0;

    private double minImaginary = -1.5;
    private double maxImaginary = 1.5;

    public double mapX(int x, int width) {
        return minReal + (x / (double) width) * (maxReal - minReal);
    }

    public double mapY(int y, int height) {
        return maxImaginary - (y / (double) height) * (maxImaginary - minImaginary);
    }
}