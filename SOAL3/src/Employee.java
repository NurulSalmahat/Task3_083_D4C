public class Employee extends Sortable {     
    protected String name; //diubah menjadi protected agar dapat di akses subclass
    protected double salary;
    protected int hireday;
    protected int hiremonth;
    protected int hireyear;
 
    public Employee(String n, double s, int d, int m, int y) {         
        name = n;         
        salary = s;         
        hireday = d;         
        hiremonth = m;         
        hireyear = y; 
    } 
 
    public void print() { 
        System.out.println(name + " " + salary + " " + hireyear);     
    } 
 
    public void raiseSalary(double byPercent) {         
        salary *= 1 + byPercent / 100; 
    } 
 
    public int hireYear() {         
        return hireyear; 
    } 

    @Override
    public int compare(Sortable b){
        Employee eb = (Employee) b;
        if (salary < eb.salary) return -1;
        if (salary > eb.salary) return 1;
        return 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getHireday() {
        return hireday;
    }

    public void setHireday(int hireday) {
        this.hireday = hireday;
    }

    public int getHiremonth() {
        return hiremonth;
    }

    public void setHiremonth(int hiremonth) {
        this.hiremonth = hiremonth;
    }

    public int getHireyear() {
        return hireyear;
    }

    public void setHireyear(int hireyear) {
        this.hireyear = hireyear;
    }
} 
