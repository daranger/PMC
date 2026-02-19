package uz.aut.pmc.controller;

import uz.aut.pmc.config.AppConfig;
import uz.aut.pmc.security.User;
import uz.aut.pmc.service.MissionService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AuthController authController = new AuthController();
        User currentUser = authController.authenticate();

        Scanner scanner = new Scanner(System.in);

        MissionService service = new MissionService();
        MissionController missionController = new MissionController(service);
        missionController.init();

        int choice;

        do {
            System.out.println(AppConfig.PMC_CONTROL_PANEL);

            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    missionController.startMission(currentUser);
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