package jdbc;

import java.sql.*;

public class FetchAllRecords {
    static void main(String[] args) {
        String fetchStudent = "select * from Student";
        try (
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/trainingsql", "root", "root");
                PreparedStatement pst = con.prepareStatement(fetchStudent);
        ) {
            ResultSet rs=pst.executeQuery();

            while(rs.next()){
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } ///this would throw an sql exception
    }
}