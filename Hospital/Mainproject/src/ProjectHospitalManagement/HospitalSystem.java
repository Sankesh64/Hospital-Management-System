package ProjectHospitalManagement;

import java.sql.*;
import java.util.Scanner;

public class HospitalSystem {

    private static final String url = "jdbc:mysql://localhost:3306/hospital";
    private static final String username = "root";
    private static final String password = "0309";

    public static void main(String[] args){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){

        }
        Scanner scanner = new Scanner(System.in);
        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            Patient patient = new Patient(connection, scanner);
            Doctors doctor = new Doctors(connection);
            while(true){
                System.out.println("Hospital Management System");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");
                System.out.println("Enter Your Choice");
                int choice = scanner.nextInt();

                switch (choice){
                    case 1:
                        // Add patient
                        patient.addPatient();
                        System.out.println();
                    case 2:
                        // View Patient
                        patient.viewPatient();
                        System.out.println();
                    case 3:
                        // view Doctors
                        doctor.viewDoctors();
                        System.out.println();
                    case 4:
                        // Book appointment
                        bookAppointment(patient, doctor, connection, scanner);
                        System.out.println();

                    case 5:
                        return;
                    default:
                        System.out.println("Enter valid choice");
                }
            }
        }catch (SQLException e){
            e.printStackTrace();

        }

    }


    public static void bookAppointment(Patient patient, Doctors doctors, Connection connection, Scanner scanner){
        System.out.println("Enter Patient Id: ");
        int patientsId = scanner.nextInt();
        System.out.println("Enter Doctor Id: ");
        int doctorId = scanner.nextInt();
        System.out.println("Enter appointment date (yyyy-MM-DD): ");
        String appointmentDate = scanner.next();
        if(patient.getPatientById(patientsId) && doctors.getDoctorsById(doctorId)){
            if(checkDoctoravailability(doctorId, appointmentDate, connection)){
                String appointmentQuery = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALAUES(?, ?, ?)";
                try{
                    PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuery);
                    preparedStatement.setInt(1,patientsId);
                    preparedStatement.setInt(2, doctorId);
                    preparedStatement.setString(3,appointmentDate);
                    int rowsaffected = preparedStatement.executeUpdate();
                    if(rowsaffected>0){
                        System.out.println("Appointment Booked!!");
                    }else {
                        System.out.println("Failed to Book Appointment");
                    }
                }catch (SQLException e){
                    e.printStackTrace();
                }
            }
        }else {
            System.out.println("Either Doctor or Patient doesn't Exist!!");
        }
    }

    public static boolean checkDoctoravailability(int doctorId, String appointmentDate, Connection connection){
        String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id =? AND appointment_date = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, doctorId);
            preparedStatement.setString(2, appointmentDate);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                int count = resultSet.getInt(1);
                if(count==0){
                    return true;
                }else{
                    return false;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }


}
