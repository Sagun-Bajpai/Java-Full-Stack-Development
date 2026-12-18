import java.util.ArrayList;
class Course {
    String courseName;
    ArrayList<String>enrolledStudents;

    static int maxCapacity;

    //constructor
     Course(String courseName){
         this.courseName=courseName;
         enrolledStudents=new ArrayList<>();

     }

     //instance method to enroll a student
     void enrolledStudents(String studentName){
         if(enrolledStudents.size()< maxCapacity){
             enrolledStudents.add(studentName);
             System.out.println(studentName +" enrolled successfully");
         }else{
             System.out.println("Course is full!");
         }
     }

     //instance method to unenrolled a student
    void unenrolledStudents(String studentName){
         if(enrolledStudents.remove(studentName)){
             System.out.println(studentName+"unenrolled successfully!");
         }else{
             System.out.println("Student not found");
         }
    }

    //static method to set maximum capacity
    static void setMaximumCapacity(int capacity){
         maxCapacity=capacity;

    }

    //main method
    public static void main(String[]args){
         Course.setMaximumCapacity(5);
         Course c1=new Course("Java");
         c1.enrolledStudents("Mohan");
        c1.enrolledStudents("Priya");

        c1.enrolledStudents("Krishna");

        c1.unenrolledStudents("Madhav");
        c1.enrolledStudents("Sagun");
        c1.enrolledStudents("Krishna");
        c1.enrolledStudents("Prinsi");


    }



}
