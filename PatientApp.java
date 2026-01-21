package com.patient.main;

import com.patient.dao.*;
import java.util.Scanner;

public class PatientApp {

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAOImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Patient Record System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> dao.addPatient();
                case 2 -> dao.viewPatient();
                case 3 -> dao.updatePatient();
                case 4 -> dao.deletePatient();
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}
