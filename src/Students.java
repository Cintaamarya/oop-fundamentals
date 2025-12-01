public class Students {
    private String studentId;
    private String nama;
    private String major;
    private int enrollmentYear;
    private double gpa;
    private int totalStudens;

    public Students(String studentId, String nama, String major, int enrollmentYear, double gpa, int totalStudent){
        this.studentId = studentId;
        this.nama = nama;
        this.major = major;
        this.enrollmentYear = enrollmentYear;
        this.gpa = gpa;
        this.totalStudens = totalStudent;
    }
    public String getStudentId(){
        return studentId;
    }
    public String getNama() {
        return nama;
    }
    public String getmajor() {
        return major;
    }
    public int getEnrollmentYear() {
        return enrollmentYear;
    }
    public double getGpa() {
        return gpa;
    }
    public int getTotalStudens() {
        return totalStudens;
    }

    public void setStudentId(String studentId) {
        if (studentId != null && !studentId.trim().isEmpty()) {
            this.studentId = studentId;
        }else{
            System.out.println("Student ID");

        }
    }
    public void setname(String name){
        if(name != null && !name.trim().isEmpty()) {
        }else{
            System.out.println("Nama tidak boleh kosong!");
        }
    }
    public void setMajor(String major){
        System.out.println("Major: ");
    }
    public void setgpa(double gpa){
        if(gpa > 0.0) {
        }else{
            System.out.println("gpa: ");
        }
    }
    public void setEnrollmentYear(int enrollmentYear){
        if(enrollmentYear >2015){
        }else{
            System.out.println("Enrollment Year: ");
        }
    }
    public void setTotalStudens(int totalStudent){
        System.out.println("Total Student: ");
    }

}



