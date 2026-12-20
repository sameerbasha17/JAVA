import java.sql.*;


public class Demo2
{
    public static void main(String[] as) throws Exception
    {
        Class.forName("org.sqlite.JDBC");

        Connection con = DriverManager.getConnection("jdbc:sqlite:C://sqlight//organization.db");  

        Statement stm = con.createStatement();

        ResultSet rs = stm.executeQuery("select Name,StudentId from student");

        while(rs.next())
        {
            System.out.println(rs.getString("Name") + "  " + rs.getInt(2));
        }

        rs.close();
        stm.close();
        con.close();

    }
}