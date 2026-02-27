/** 
 * The Circle class models a circle with a radius and color. 
 */ 
public class Circle { // Save as "Circle.java" 
    // private instance variable, not accessible from outside this class     
    private double radius;
    private String color; 
 
    // Constructors (overloaded) 
    /** Constructs a Circle instance with default value for radius and color */     
    public Circle() { // 1st (default) constructor         
        radius = 1.0;         
        color = "red"; 
    } 
 
    /** Constructs a Circle instance with the given radius and default color */     
    public Circle(double r) { // 2nd constructor with radius       
        this.radius = r;         
        this.color = "red"; 
    } 

    /** Constructs a Circle instance with the given radius and default color */     
    public Circle(double r, String color) { // 3rd constructor with radius and color     
        this.radius = r;         
        this.color = color; 
    } 
 
    /** Returns the radius */     
    public double getRadius() { 
        return radius; 
    } 

    //Setter untuk height tidak diwajibkan 
    // karena nilai height telah ditentukan melalui constructor dan tidak terdapat kebutuhan perubahan nilai setelah objek dibuat. 
    // Namun setter tetap dapat ditambahkan untuk meningkatkan fleksibilitas desain kelas.
    public void setRadius(double radius) {
        if (radius < 0) {
            this.radius = radius;
        } else {
            System.err.println("Height harus lebih dari 0");
        }
    }

    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }

    /** Returns the area of this Circle instance */     
    public double getArea() {         
        return radius * radius * Math.PI; 
    } 
 
    /** * Return a self-descriptive string of this instance in the form of      * Circle[radius=?,color=?]  
     */ 
    @Override //override ini adalah anotasi yang dipakai untuk menandai bahwa sebuah method sedang menimpa method dari superclass.
    public String toString() {         
        return "Circle[radius=" + radius + " color=" + color + "]";  
    }

}