package uz.aut.pmc.controller;

import uz.aut.pmc.security.User;
import uz.aut.pmc.service.MissionService;

public class MissionController {

    private final MissionService service;

    public MissionController(MissionService service) {
        this.service = service;
    }

    public void startMission(User user) {
        try {
            service.startMission(user);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void init(){
        service.initTransports();
    }
}
