import java.sql.*;
public class jdbcDAO2 {
    public static void main(String[] args) throws SQLException {
        EmployeeDAO1 doa1 = new EmployeeDAO1();
        Employee1 empl1 = doa1.addEmp();
    }
}
class EmployeeDAO1{
    Employee1 emp = new Employee1();
    public Employee1 addEmp() throws SQLException {
    String name = "Haveri";
    int id = 9;
    String url = "jdbc:postgresql://localhost:5432/Tables";
    String password = "2004";
    String username = "postgres";
    String query = "insert into employee values (?,?) ";
    Connection con = DriverManager.getConnection(url,username,password);
    PreparedStatement pst = con.prepareStatement(query);
    pst.setInt(1,id);
    pst.setString(2,name);
    int rows = pst.executeUpdate();
    System.out.println(rows);
    pst.close();
    con.close();
    return emp;
    }
}

class Employee1{
    int Emp_id;
    String Emp_name;
}