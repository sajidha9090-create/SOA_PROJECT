package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import soa.entity.Station;
import soa.repository.StationRepository;

@Service
public class StationService {

    StationRepository SR;

    public StationService(StationRepository SR) {
        this.SR = SR;
    }

    public Station addStation(Station station) {
        return SR.save(station);
    }

    public List<Station> getAllStations() {
        return SR.findAll();
    }

    public Station getStationById(Long id) {
        return SR.findById(id).orElse(null);
    }

    public Station updateStation(Long id, Station station) {

        Station existing = SR.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(station.getName());
            existing.setLocation(station.getLocation());
            existing.setTotalSlots(station.getTotalSlots());
            existing.setAvailableSlots(station.getAvailableSlots());
            existing.setStatus(station.getStatus());
            existing.setCurrentLoad(station.getCurrentLoad());
            existing.setMaxLoad(station.getMaxLoad());

            return SR.save(existing);
        }

        return null;
    }

    public void deleteStation(Long id) {
        SR.deleteById(id);
    }
}