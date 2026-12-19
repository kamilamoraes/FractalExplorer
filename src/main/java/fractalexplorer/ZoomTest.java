package fractalexplorer;

public class ZoomTest {

    public static void main(String[] args) {

        CoordinateMapper mapper = new CoordinateMapper();

        System.out.println("Zoom inicial:");

        System.out.println("Left: " + mapper.mapX(0, 1000));
        System.out.println("Right: " + mapper.mapX(1000, 1000));

        mapper.setZoom(2.0);

        System.out.println("\nZoom 2x:");

        System.out.println("Left: " + mapper.mapX(0, 1000));
        System.out.println("Right: " + mapper.mapX(1000, 1000));

        mapper.setCenter(0.0, 0.0);

        System.out.println("\nCentro atualizado:");

        System.out.println("Left: " + mapper.mapX(0, 1000));
        System.out.println("Right: " + mapper.mapX(1000, 1000));
    }
}