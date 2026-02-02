/*
 * Project: PMC – Mission Control System
 * Course: Software Engineering
 * Instructor: Dr. Shirin
 *
 * Team Members (Developers):
 * - Khondamir Ar*****
 * - Leonard Br*****
 * - Alisher Ka*******
 * - Roman Mo******
 *
 * Description:
 * This project is built using layered architecture similar to Spring style.
 * It demonstrates usage of variables, constants, conditional statements,
 * loops, methods, static configuration, recursion, and user interaction.
 */

package uz.aut.pmc.controller;


import uz.aut.pmc.config.AppConfig;
import uz.aut.pmc.service.MissonService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        MissonService service = new MissonService();
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            System.out.println(AppConfig.PMC_CONTROL_PANEL);

            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    service.starMission();
                    break;
                case 2:
                    service.printAllTransports();
                    break;
                case 3:
                    service.processTransports();
                    break;
                case 4:
                    service.runDepartmentAnalysis();
                    break;
                case 5:
                    int total = service.calculateTotalSpeed(0, 0);
                    System.out.println("Total speed of all transports: " + total);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

    }
}