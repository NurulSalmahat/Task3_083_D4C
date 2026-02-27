import java.util.Calendar; 
import java.util.GregorianCalendar; 
 
class Manager extends Employee { 
    private String secretaryName; 
 
    public Manager(String n, double s, int d, int m, int y) {         
        super(n, s, d, m, y); 
        secretaryName = ""; 
    } 
 
    @Override 
    public void raiseSalary(double byPercent) { 
        // Menambahkan bonus 1/2% untuk setiap tahun masa kerja         
        GregorianCalendar today = new GregorianCalendar();         
        int currentYear = today.get(Calendar.YEAR);         
        double bonus = 0.5 * (currentYear - hireYear()); 
 
        super.raiseSalary(byPercent + bonus); 
    } 
 
    public String getSecretaryName() {      
        return secretaryName; 
    }

    public void setSecretaryName(String secretaryName) {
        this.secretaryName = secretaryName;
    }

    //sebenarnya hanya pakai getter saja sudah cukup
    //karena secretaryName tidak harus berubah-ubah
    //tetapi memakai setter menjadikannya lebih fleksibel
}

