public class CircleFactory implements ShapeFactory{
    @Override
    public Shape CreateShape(){
        return new Circle();
    }
}
