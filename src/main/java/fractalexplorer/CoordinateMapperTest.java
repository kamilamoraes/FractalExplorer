package fractalexplorer;

public class CoordinateMapperTest {

    public static void main(String[] args) {

        CoordinateMapper mapper = new CoordinateMapper();

        System.out.println("Left: " + mapper.mapX(0, 1000));
        System.out.println("Center: " + mapper.mapX(500, 1000));
        System.out.println("Right: " + mapper.mapX(1000, 1000));

        System.out.println("Top: " + mapper.mapY(0, 700));
        System.out.println("Middle: " + mapper.mapY(350, 700));
        System.out.println("Bottom: " + mapper.mapY(700, 700));
    }
}