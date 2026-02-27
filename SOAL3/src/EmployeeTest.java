public class EmployeeTest { 
    public static void main(String[] args) { 
        //membuat objek Employee
        Employee e1 = new Employee("Aradya", 450000000, 1, 1, 2021);
        Employee e2 = new Employee("Balqis", 435000000, 1, 1, 2019);

        //memanggil method compare() dari class Employee untuk membandingkan
        int result = e1.compare(e2);

        if(result < 0)
            System.out.println("Gaji Aradya lebih kecil dari Budi");
        else if(result > 0)
            System.out.println("Gaji Aradya lebih besar dari Balqis");
        else
            System.out.println("Gaji Aradya sama dengan Balqis");
    }
}