package com.practice.baseballplayertracker;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;
@RestController

public class BaseballPlayerController {

    List<BaseballPlayer> players = new ArrayList<>();

    @GetMapping("/players")
    public List<BaseballPlayer> getPlayers() {
        return players;
    }

    @GetMapping("/players/team/{team}")
    public List<BaseballPlayer> getPlayersByTeam(@PathVariable String team) {
        return players.stream().filter(player -> player.getTeam().equals(team)).toList();
    }

    @PostMapping("/players")
    public void addPlayer(@RequestBody BaseballPlayer baseballPlayer) {
        players.add(baseballPlayer);
        System.out.println(players);
    }

    @DeleteMapping("/players/{name}")
    public void deletePlayer(@PathVariable String name) {
        players.removeIf(player -> player.getName().equals(name));
    }

}
