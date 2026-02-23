package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Student {
    static void main(String[] args) {
        String createStudent="create table Student (stuId int primary key,stuName varchar(25),marks int)";
        try(
                Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3307/trainingsql","root","root");
                PreparedStatement pst=con.prepareStatement(createStudent);
        ){
            int count=pst.executeUpdate();
            System.out.println("table created "+count);

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
