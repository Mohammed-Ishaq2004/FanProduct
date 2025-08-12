package com.example.demo.controller;


import com.example.demo.services.FanService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FanController {
    private FanService fanService;
    @Autowired
    public FanController(FanService fanService) {
        this.fanService = fanService;
    }


    @GetMapping("/fan/switchon/{fanNumber}")
    public String switchOn(@PathVariable Integer fanNumber) {
        fanService.switchOn(fanNumber);
        return " Fan " + fanNumber + "switched on successfully!";
    }

    @GetMapping("/fan/switchoff/{fanNumber}")
    public String switchOff(@PathVariable Integer fanNumber) {
        fanService.switchOff(fanNumber);
        return " Fan " + fanNumber + "switched off successfully!";
}
    @GetMapping("/fan/increase/{fanNumber}")
    public String increase(@PathVariable Integer fanNumber) {
        return fanService.increase(fanNumber);
    }

    @GetMapping("/fan/decrease/{fanNumber}")
    public String decrease(@PathVariable Integer fanNumber) {
        return fanService.decrease(fanNumber);
    }

    @GetMapping("/fan/report")
    public String report() {
        return fanService.report();
    }

}