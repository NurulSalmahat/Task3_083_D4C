public class Shape {
    protected String color; //protected bisa di akses classnya sendiri, di subclass, dan di package yang sama
    protected boolean filled;

    public Shape(){ //default
        color = "green";
        filled = true;
    }

    public Shape(String color, boolean filled){
        this.color = color;
        this.filled = filled;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled(){
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }
    
    @Override
    public String toString(){
        return "A Shape with color of " + color + " and" + (filled ? " filled" : "not filled");
    }
}
