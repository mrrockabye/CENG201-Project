public class Student {
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits; // Bu değerleri private olarak atamamın nedeni encapsulation kuralını kullanıp başka sınıflardan bozuk değerler atanmasını engellemektir.
    //Constructor kısmı
public Student(int studentId, String name , String department, double gpa,int completedCredits){
    this.studentId = studentId;
    this.name = name;
    this.department = department;
    this.gpa = gpa;
    this.completedCredits = completedCredits;
    }
    //Diğer tasklerde değerleri okuyabilmemiz için Getter metodları:
    public int getStudentId(){
    return studentId;
    }
    public String getName(){
    return name;
    }
    public String getDepartment(){
    return department;
    }
    public double getGpa(){
    return gpa;
    }
    public int getCompletedCredits(){
    return completedCredits;
    }
    //Olası ihtiyaç durumunda değerleri değiştirmek için Setter metodları:
    //Bunlarda void kullanmamızın nedeni, geriye bir değer döndürmüyor olması sadece verilen değerle güncelliyor.
    public void setStudentId(int studentId){
    this.studentId = studentId;
    }
    public void setName(String name){
    this.name = name;
    }
    public void setDepartment(String department){
    this.department = department;
    }
    public void setGpa(double gpa){
    this.gpa = gpa;
    }
    public void setCompletedCredits(int completedCredits){
    this.completedCredits = completedCredits;
    }
    @Override
    public String toString(){
    return "ID: " + studentId + "| Name: " + name + " | Dept: " + department + " | GPA: " + gpa + " | Credits: " + completedCredits;
    }
}
