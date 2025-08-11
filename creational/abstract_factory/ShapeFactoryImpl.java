package creational.abstract_factory;

public class ShapeFactoryImpl implements ShapeFactory{
    @Override
    public Shape createCircle(){
      return new Circle();
    }
    public Shape createRectangle(){
       return new Rectangle();
    }
    public Shape createSquare(){
       return new Square();
    }
}
