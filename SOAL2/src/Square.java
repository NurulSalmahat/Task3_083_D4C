public class Square extends Rectangle {
    public Square(){
        super(1.0, 1.0); 
    }

    public Square(double side){ //side hanya parameter method/constructor
        super(side, side);      //Call superclass Rectangle(double, double)
    }

    public Square(double side, String color, boolean filled){
        super(side, side, color, filled);
    }

    public double getSide(){
        return width;
    }

    public void setSide(double side){
        width = side;
        length = side;
    }

    @Override
    public void setWidth(double side){
        setSide(side);
    }

    @Override
    public void setLength(double side){
        setSide(side);
    }

    @Override
    public String toString(){
        return "A Square with side = " + width + ", which is a subclass of " + super.toString();
    }
}
