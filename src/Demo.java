import java.sql.*;
public class Demo {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/Tables";
        String username = "postgres";
        String password = "2004";
        String query = "insert into Employee values (?,?)";
        int Emp_id = 8;
        String Emp_name = "Hangal";
        Connection con = DriverManager.getConnection(url, username, password);
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1,Emp_id);
        pst.setString(2,Emp_name);
        int rows = pst.executeUpdate();
        System.out.println(rows +" rows effected");
        con.close();
        pst.close();

    }
}
