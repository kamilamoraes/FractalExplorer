package fractalexplorer;

public class CoordinateMapper {

    private double minReal = -2.0;
    private double maxReal = 1.0;

    private double minImaginary = -1.5;
    private double maxImaginary = 1.5;

    private double zoom = 1.0;

    private double centerReal = -0.5;
    private double centerImaginary = 0.0;

    public double mapX(int x, int width) {
        double range = (maxReal - minReal) / zoom;

        return centerReal - range / 2.0
            + (x / (double) width) * range;
        }

    public double mapY(int y, int height) {
        double range = (maxImaginary - minImaginary) / zoom;

        return centerImaginary + range / 2.0
            - (y / (double) height) * range;
    }

    public void setZoom(double zoom) {
        if (zoom > 0) {
            this.zoom = zoom;
        }
    }

    public void setCenter(double real, double imaginary) {
        this.centerReal = real;
        this.centerImaginary = imaginary;
    }
}