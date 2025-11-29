public class SquareFactory implements ShapeFactory{
    @Override
    public Shape CreateShape(){
        return new Square();
    }
}
