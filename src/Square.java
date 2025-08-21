public class Square extends TwoDimensionalShape{
    private double side;

    public Square(double side){
        this.side = side;
    }

    public double getArea(){
        return side * side;
    }

    public String getDescription(){
        return "A square of side " + side;
    }
}
