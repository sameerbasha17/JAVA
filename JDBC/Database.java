
import java.sql.*;
public class Database 
{
    public static void main(String[] as) throws Exception
    {
        Class.forName("org.sqlite.JDBC");    

        Connection con = DriverManager.getConnection("jdbc:sqlite:C://sqlight//organization.db");
        Statement stm = con.createStatement();
        ResultSet rs = stm.executeQuery("select * from department");

        int deptid;
        String deptName;

        while(rs.next())
        {
            deptid = rs.getInt("deptid");
            deptName = rs.getString("deptName");

            System.out.println("deptid : " + deptid + " , deptName = " + deptName);
        }
    }
}
