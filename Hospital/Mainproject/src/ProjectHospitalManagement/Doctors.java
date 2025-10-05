package ProjectHospitalManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctors {

    private final Connection connection;
    private Scanner scanner;

    public Doctors(Connection connection){
        this.connection = connection;
        this.scanner = scanner;
    }



    public void viewDoctors(){
        String query = "select * from doctors";

        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Doctors: ");
            System.out.println("+------------+-----------------------+-----------------------+"); // Using Format Specifer
            System.out.println("| Doctors Id | Name                  |Specialization         |");
            System.out.println("+------------+-----------------------+-----------------------+");

            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");

                String gender = resultSet.getString("specialization");
                System.out.printf("|%-12s|%-20s|%-21|\n", id, name, connection);
                System.out.println("+------------+-----------------------+-----------------------+");

            }

        } catch (SQLException e){
            e.printStackTrace();

        }
    }


    public boolean getDoctorsById(int id){
        String query = "SELECT * FROM doctors WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return false;
    }
}
