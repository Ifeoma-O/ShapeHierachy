public class ShapeTest {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[]{
                new Circle(5), new Square(4), new Triangle(6,3),
                new Sphere(3), new Cube(2), new Tetrahedron(4)
        };

        for (Shape shape: shapes){
            System.out.println(shape.getDescription());

            if (shape instanceof TwoDimensionalShape){
                TwoDimensionalShape twoD = (TwoDimensionalShape) shape;
                System.out.printf("Area: %.2f%n%n", twoD.getArea());
            }
            else if (shape instanceof ThreeDimensionalShape) {
                ThreeDimensionalShape threeD = (ThreeDimensionalShape) shape;
                System.out.printf("Surface Area: %.2f%n", threeD.getArea());
                System.out.printf("Volume: %.2f%n%n", threeD.getVolume());
            }
        }
    }
}
