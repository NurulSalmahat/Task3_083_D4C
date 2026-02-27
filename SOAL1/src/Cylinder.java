public class Cylinder extends Circle { // Save as "Cylinder.java"     
    private double height; // private variable 
 
    // Constructor with default color, radius and height     
    public Cylinder() {         
        super(); // call superclass no-arg constructor Circle()         
        this.height = 1.0; 
    } 
 
    // Constructor with default radius, color but given height     
    public Cylinder(double height) {         
        super(); // call superclass no-arg constructor Circle()         
        this.height = height; 
    } 
 
    // Constructor with default color, but given radius, height     
    public Cylinder(double radius, double height) {         
        super(radius); // call superclass constructor Circle(radius)         
        this.height = height; 
    } 
 
    // A public method for retrieving the height
    public double getHeight() { 
        return height; 
    } 

    public double getBaseArea() {
        return super.getArea();
    }

    @Override
    public double getArea() {
        double r = getRadius();
        return 2 * Math.PI * r * height + 2 * super.getArea();
    }
 
    // A public method for computing the volume of cylinder     
    // use superclass method getArea() to get the base area     
    public double getVolume() {         
        return super.getArea() * height; 
    }

    //Setter untuk height tidak diwajibkan 
    // karena nilai height telah ditentukan melalui constructor dan tidak terdapat kebutuhan perubahan nilai setelah objek dibuat. 
    // Namun setter tetap dapat ditambahkan untuk meningkatkan fleksibilitas desain kelas.
    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.err.println("Height harus lebih dari 0");
        }
    }

}