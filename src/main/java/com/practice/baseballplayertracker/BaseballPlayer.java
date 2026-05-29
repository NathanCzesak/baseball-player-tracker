package com.practice.baseballplayertracker;

import org.springframework.web.bind.annotation.RequestBody;

public class BaseballPlayer {

    private String name;
    private String team;
    private String position;
    private double batAvg;

    public BaseballPlayer(String name, String team, String position, double batAvg) {
        this.name = name;
        this.team = team;
        this.position = position;
        this.batAvg = batAvg;
    }

    public String getName() {
        return name;
    }
    public String getTeam() {
        return team;
    }
    public String getPosition() {
        return position;
    }
    public double getBatAvg() { return batAvg; }
    public String toString(){
        return "name: " + name
                + "|| team: " + team
                + "|| position: " + position
                + "|| batAvg: " + batAvg;
    }

}
