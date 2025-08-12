package com.example.demo.services;

import com.example.demo.fan.Fan;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class FanService {
    ArrayList<Fan> fanArrayList = new ArrayList<>();
    int overAllCount = 0;
    int countOfFansOn = 0;
    Fan f1 = new Fan();


    public FanService() {
        int i = 1;
        while (i <= 180) {
            //Creating the fan
            Fan f = new Fan();
            //Adding the fan to warehouse(Fan arraylist)
            fanArrayList.add(f);
            i++;
        }
    }
    public void switchOn(Integer fanNumber) {
        Fan f1 = fanArrayList.get(fanNumber);
        if (f1.isSwitchedOn() == false) {
            System.out.println("Starting the fan");
            f1.switchOnTheFan();
            overAllCount++;
            countOfFansOn++;
        } else {
            System.out.println("Fan is already running");
        }
    }

    public void switchOff(Integer fanNumber) {
        Fan f1 = fanArrayList.get(fanNumber);
        f1.switchOfTheFan();
        System.out.println("Fan is switched");
        overAllCount++;
        countOfFansOn--;

    }

    public String increase(Integer fanNumber) {
        Fan f1 = fanArrayList.get(fanNumber);
        f1.increaseSpeed();
        overAllCount++;
        return "Fan " + fanNumber + " speed increased to " + f1.getSpeed();
    }

    public String decrease(Integer fanNumber) {
        Fan f1 = fanArrayList.get(fanNumber);
        f1.decreaseSpeed();
        overAllCount++;
        return "Fan " + fanNumber + " speed decreased to " + f1.getSpeed();
    }

    public String report() {
        return "Fans ON: " + countOfFansOn + ", Total operations: " + overAllCount;
    }


}