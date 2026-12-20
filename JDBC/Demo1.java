import java.sql.*;

public class Demo1
{
    public static void main(String[] as) throws Exception
    {
        Class.forName("org.sqlite.JDBC");

        Connection con = DriverManager.getConnection("jdbc:sqlite:C://sqlight//organization.db");

        Statement stm = con.createStatement();

        ResultSet rs = stm.executeQuery("select * from student");

        while(rs.next())
        {
            System.out.print(rs.getInt(1) + " ");
            System.out.print(rs.getString(2) + " ");
            System.out.print(rs.getString(3) + " ");
            System.out.println(rs.getInt(4) + " ");
        }

        rs.close();
        con.close();
    }
}