package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecords {
    static void main(String[] args) {
        String insertStudent="insert into Student(stuId,stuName,marks) values (?,?,?)";
        try(
                Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3307/trainingsql","root","root");
                PreparedStatement pst=con.prepareStatement(insertStudent);
        ){

            pst.setInt(1,100);
            pst.setString(2,"ramu");
            pst.setInt(3,80);
            pst.addBatch();

            pst.setInt(1,400);
            pst.setString(2,"sanjana");
            pst.setInt(3,45);
            pst.addBatch();

            pst.setInt(1,125);
            pst.setString(2,"Niha");
            pst.setInt(3,85);
            pst.addBatch();

            pst.setInt(1,105);
            pst.setString(2,"Nikhitha");
            pst.setInt(3,98);
            pst.addBatch();

            pst.setInt(1,120);
            pst.setString(2,"rakesh");
            pst.setInt(3,85);
            pst.addBatch();


            con.setAutoCommit(false);
            try{
                pst.executeBatch();
                con.commit();
            }catch (SQLException s){
                con.rollback();
                con.setAutoCommit(true);
                s.printStackTrace();
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}