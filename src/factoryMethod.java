public class factoryMethod{
    public Shape factoryMethod(ShapeType shapeType){
        Shape shape;
        if(shapeType == ShapeType.Circle){
            ShapeFactory factory = new CircleFactory();
            shape = factory.CreateShape();
        }else if(shapeType == ShapeType.Square){
            ShapeFactory factory = new SquareFactory();
            shape = factory.CreateShape();
        }else{
            throw new IllegalStateException("shape does not exist");
        }
        return shape;
    }
}
