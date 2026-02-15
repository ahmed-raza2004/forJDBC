import java.beans.PropertyEditorSupport;
import java.sql.*;
public class jdbcDAO {

    public static void main(String[] args) throws SQLException {
        EmployeeDAO dao = new EmployeeDAO();
        Employee empl = dao.employee(8);
        System.out.println(empl.Emp_name);
    }
}
class EmployeeDAO{
    public static Employee employee(int id) throws SQLException {
        Employee emp = new Employee();
        String url = "jdbc:postgresql://localhost:5432/Tables";
        String password = "2004";
        String username = "postgres";
        String query = "select Emp_name from employee where Emp_id="+id;
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        rs.next();
        emp.Emp_name= rs.getString(1);
        con.close();
        st.close();
        return emp;
    }
}
class Employee{
    int Emp_id;
    String Emp_name;
}
