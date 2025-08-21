public class Tetrahedron extends ThreeDimensionalShape{
    private double side;

    public Tetrahedron(double side){
        this.side = side;
    }

    @Override
    public double getArea() {
        return Math.sqrt(3 * side * side);
    }

    @Override
    public double getVolume(){
        return (Math.pow(side,3) * Math.sqrt(2))/12;
    }

    @Override
    public String getDescription() {
        return "A Tetrahedron of side " + side;
    }
}


