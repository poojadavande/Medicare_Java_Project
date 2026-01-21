package com.patient.dao;

import com.patient.util.DBUtil;
import java.sql.*;
import java.util.Scanner;

public class PatientDAOImpl implements PatientDAO {

    Scanner sc = new Scanner(System.in);

    // 1. ADD PATIENT
    public void addPatient() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        String sql = "INSERT INTO patient VALUES (?,?,?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, gender);
            ps.setString(5, disease);
            ps.setString(6, contact);

            ps.executeUpdate();
            System.out.println("Patient Added Successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. VIEW PATIENT
    public void viewPatient() {

        System.out.println("\n1. View by ID");
        System.out.println("2. View by Name");
        System.out.println("3. View by Gender");
        System.out.println("4. View All");
        System.out.print("Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String sql = "";

        try (Connection con = DBUtil.getConnection()) {

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sql = "SELECT * FROM patient WHERE id=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setInt(1, id);
                    display(ps.executeQuery());
                }

                case 2 -> {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    sql = "SELECT * FROM patient WHERE name=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, name);
                    display(ps.executeQuery());
                }

                case 3 -> {
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    sql = "SELECT * FROM patient WHERE gender=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, gender);
                    display(ps.executeQuery());
                }

                case 4 -> {
                    Statement st = con.createStatement();
                    display(st.executeQuery("SELECT * FROM patient"));
                }

                default -> System.out.println("Invalid Choice");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. UPDATE PATIENT
    public void updatePatient() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("\nWhat do you want to update?");
        System.out.println("1. Name");
        System.out.println("2. Age");
        System.out.println("3. Gender(F/M)");
        System.out.println("4. Disease");
        System.out.println("5. Contact");
        System.out.print("Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String column = "", value = "";

        switch (choice) {
            case 1 -> { column = "name"; System.out.print("New Name: "); value = sc.nextLine(); }
            case 2 -> { column = "age"; System.out.print("New Age: "); value = sc.nextLine(); }
            case 3 -> { column = "gender"; System.out.print("New Gender: "); value = sc.nextLine(); }
            case 4 -> { column = "disease"; System.out.print("New Disease: "); value = sc.nextLine(); }
            case 5 -> { column = "contact"; System.out.print("New Contact: "); value = sc.nextLine(); }
            default -> { System.out.println("Invalid Option"); return; }
        }

        String sql = "UPDATE patient SET " + column + "=? WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, value);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Updated Successfully" : "Patient Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. DELETE PATIENT
    public void deletePatient() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM patient WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Patient Deleted" : "Patient Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // COMMON DISPLAY METHOD (OOPS REUSE)
    private void display(ResultSet rs) throws SQLException {
        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("gender") + " | " +
                    rs.getString("disease") + " | " +
                    rs.getString("contact"));
        }
        if (!found)
            System.out.println("No Records Found");
    }
}
