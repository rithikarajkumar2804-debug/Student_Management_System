import java.util.Scanner; 
 
class PersonalDetails {    
    String name;     
    int age; 
    String fatherName; 
    String motherName;     
    String address;     
    float phoneNumber; 
 
    PersonalDetails(String name, int age, String fatherName,String motherName, String address, float phoneNumber) {         this.name = name;         this.age = age;         this.fatherName = fatherName;         this.motherName = motherName;         this.address = address;         this.phoneNumber = phoneNumber; 
    } 
 
    void displayPersonalDetails() { 
        System.out.println("Student Name: " + name); 
        System.out.println("Age: " + age); 
        System.out.println("Father Name: " + fatherName); 
        System.out.println("Mother Name: " + motherName); 
        System.out.println("Address: " + address);         
        System.out.println("Phone Number: " + phoneNumber); 
    } 
} 
 
class AcademicDetails {     
    int sslcMark;     
    double sslcPercentage;     
    int hscMark;     
    double hscPercentage; 
    String disciplineGrade; 
 
    AcademicDetails(int sslcMark, double sslcPercentage, int hscMark, double hscPercentage,String disciplineGrade) { 
                this.sslcMark = sslcMark;         
                this.sslcPercentage = sslcPercentage;         
                this.hscMark = hscMark;         
                this.hscPercentage = hscPercentage;         
                this.disciplineGrade = disciplineGrade; 
    } 
 
    void displayAcademicDetails() { 
        System.out.println("SSLC Mark: " + sslcMark); 
        System.out.println("SSLC Percentage: " + sslcPercentage); 
        System.out.println("HSC Mark: " + hscMark); 
        System.out.println("HSC Percentage: " + hscPercentage); 
        System.out.println("Discipline Grade: " + disciplineGrade); 
    } 
} 
 
class AttendanceDetails {     
    int totalDays;     
    int presentDays; 
 
    AttendanceDetails(int totalDays, int presentDays) {         
        this.totalDays = totalDays;         
        this.presentDays = presentDays; 
    } 
 
    void displayAttendance() { 
        double percentage = (presentDays * 100.0) / totalDays; 
        System.out.println("Total Working Days: " + totalDays); 
        System.out.println("Days Present: " + presentDays); 
        System.out.println("Attendance Percentage: " + percentage + "%"); 
    } 
} 
 
public class StudentManagementSystem {
         public static void main(String[] args) { 
 
        Scanner s = new Scanner(System.in); 
 
        System.out.print("Enter Student Name: "); 
        String name = s.nextLine(); 
 
        System.out.print("Enter Age: "); 
        int age = s.nextInt();         s.nextLine(); 
 
        System.out.print("Enter Father Name: "); 
        String fatherName = s.nextLine(); 
 
        System.out.print("Enter Mother Name: "); 
        String motherName = s.nextLine(); 
 
        System.out.print("Enter Address: "); 
        String address = s.nextLine(); 
 
        System.out.print("Enter Phone Number: ");         
        float phoneNumber = s.nextFloat(); 
 
        System.out.print("Enter SSLC Mark: ");         
        int sslcMark = s.nextInt(); 
 
        System.out.print("Enter SSLC Percentage: ");         
        double sslcPercentage = s.nextDouble(); 
 
        System.out.print("Enter HSC Mark: ");         
        int hscMark = s.nextInt(); 
 
        System.out.print("Enter HSC Percentage: ");         
        double hscPercentage = s.nextDouble();         
        s.nextLine(); 
 
        System.out.print("Enter Discipline Grade: "); 
        String disciplineGrade = s.nextLine(); 
 
        System.out.print("Enter Total Working Days: ");         
        int totalDays = s.nextInt(); 
 
        System.out.print("Enter Days Present: ");         
        int presentDays = s.nextInt(); 
 
        PersonalDetails p = new PersonalDetails(name, age, fatherName, motherName, address, phoneNumber); 
 
        AcademicDetails a = new AcademicDetails(  sslcMark, sslcPercentage, hscMark, hscPercentage, disciplineGrade); 
 
        AttendanceDetails t = new AttendanceDetails(totalDays, presentDays); 
 
        System.out.println("\nPERSONAL DETAILS");         
        p.displayPersonalDetails(); 
 
        System.out.println("\nACADEMIC DETAILS");         
        a.displayAcademicDetails(); 
 
        System.out.println("\nATTENDANCE DETAILS");         
        t.displayAttendance(); 
 

        s.close(); 
    } 
} 

    

