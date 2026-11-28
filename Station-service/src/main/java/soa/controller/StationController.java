package soa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.entity.Station;
import soa.service.StationService;

@RestController
@RequestMapping("/api/stations")
public class StationController {

    StationService SS;

    public StationController(StationService SS) {
        this.SS = SS;
    }

    @PostMapping
    public Station addStation(@RequestBody Station station) {
        return SS.addStation(station);
    }

    @GetMapping
    public List<Station> getAllStations() {
        return SS.getAllStations();
    }

    @GetMapping("/{id}")
    public Station getStation(@PathVariable Long id) {
        return SS.getStationById(id);
    }

    @PutMapping("/{id}")
    public Station updateStation(@PathVariable Long id,
                                 @RequestBody Station station) {
        return SS.updateStation(id, station);
    }

    @DeleteMapping("/{id}")
    public String deleteStation(@PathVariable Long id) {
        SS.deleteStation(id);
        return "Station deleted successfully";
    }
}