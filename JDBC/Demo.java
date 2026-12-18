//import required package
package JDBC;
import java.sql.*;
import java.util.Scanner;

public class Demo {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        try{
            //load driver 2
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create Connection 3
            String url="jdbc:mysql://localhost:3306/college";
            String userName="root";
            String password="Sagunbajpai@123";
            Connection con=DriverManager.getConnection(url,userName,password);

            //Create Statement 4
            //Statement stm=con.createStatement();

            //Execute Query 5
            //insert the query
            //String query="INSERT INTO student VALUE(107, 'ABC')";

            //delete the qyery
            //String query="DELETE FROM student WHERE id=102";

            //update the query
            //String query="UPDATE student SET id=111, name='Mukesh' WHERE id =101";


            //prepared Statement
            //String query="INSERT INTO student VALUES(14545,'Hum aur Code'";
           // PreparedStatement pstmt= con.prepareStatement("INSERT INTO student VALUES(?,?)");
            //Execute query
//            pstmt.setInt(1,123);
//            pstmt.setString(2,"abcd");
//            pstmt.executeUpdate();


            //stm.executeUpdate(query);
            //String query2="INSERT INTO student VALUE(106, 'Modak')";
            //stm.executeUpdate(query2);


// enter with user id and name
            PreparedStatement pstmt= con.prepareStatement("INSERT INTO student VALUES(?,?)");
            System.out.print("How many student do you want to add = ");
            int num=sc.nextInt();
            for(int i=1;i<=num;i++){
                System.out.println("Enter the data of "+i+" student");
                System.out.print("Enter your ID =  ");
                int id=sc.nextInt();
                System.out.print("Enter your name =  ");
                String name=sc.nextLine();
                System.out.println();
                pstmt.setInt(1,id);
                pstmt.setString(2,name);
                pstmt.executeUpdate();
            }


            //close Connection 6
            con.close();
            System.out.println("Data Inserted");
        }catch(Exception e){
            System.out.println(e.getMessage());

        }

    }
}
