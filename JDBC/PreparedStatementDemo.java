import java.sql.*;
import java.util.Scanner;

public class PreparedStatementDemo
{
    public static void main(String[] as) throws Exception
    {
        Class.forName("org.sqlite.JDBC");

        Connection con = DriverManager.getConnection("jdbc:sqlite:C://sqlight//organization.db");  

        PreparedStatement stm = con.prepareStatement("select Name,StudentId from student where deptid = ?");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dept id : ");
        int deptno = sc.nextInt();
        stm.setInt(1,deptno);


        ResultSet rs = stm.executeQuery();

        while(rs.next())
        {
            System.out.println(rs.getString("Name") + "  " + rs.getInt(2));
        }

        sc.close();
        rs.close();
        stm.close();
        con.close();

    }
}

/*
Output :
========
Enter dept id : 10
Vishnu  1
Sameer  7
Pravallika  8
Anshu  9
*/