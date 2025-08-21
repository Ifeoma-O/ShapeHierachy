public class Circle extends TwoDimensionalShape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    public double getArea(){
        return Math.PI * radius * radius;
    }

    public String getDescription(){
        return "A circle of radius " + radius;
    }
}

