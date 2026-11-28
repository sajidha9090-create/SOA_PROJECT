package soa.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import soa.entity.Session;
import soa.repository.SessionRepository;

@Service
public class SessionService {

    SessionRepository SR;
    DiscoveryClient DC;

    public SessionService(SessionRepository SR, DiscoveryClient DC) {
        this.SR = SR;
        this.DC = DC;
    }

    public Session startSession(Session session) {

        var instances = DC.getInstances("Station-service");

        if (instances.isEmpty()) {
            return null;
        }

        String url = instances.get(0).getUri()
                + "/api/stations/" + session.getStationId();

        StationResponse station = RestClient.create()
                .get()
                .uri(url)
                .retrieve()
                .body(StationResponse.class);

        if (station == null) {
            return null;
        }

        if (station.availableSlots <= 0) {
            return null;
        }

        // Check grid load
        if (station.currentLoad + 10 > station.maxLoad) {
            return null;
        }

        // Decrease available slot
        station.availableSlots = station.availableSlots - 1;

        // Increase grid load by 10%
        station.currentLoad = station.currentLoad + 10;

        // Update station
        RestClient.create()
                .put()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(station)
                .retrieve()
                .toBodilessEntity();

        // Start session
        session.setStartTime(LocalDateTime.now());
        session.setStatus("ACTIVE");
        session.setEnergyConsumed(0);

        return SR.save(session);
    }

    public Session stopSession(Long id) {

        Session session = SR.findById(id).orElse(null);

        if (session == null) {
            return null;
        }

        // Find Station Service
        var stationInstances = DC.getInstances("Station-service");

        if (stationInstances.isEmpty()) {
            return null;
        }

        String stationUrl = stationInstances.get(0).getUri()
                + "/api/stations/" + session.getStationId();

        StationResponse station = RestClient.create()
                .get()
                .uri(stationUrl)
                .retrieve()
                .body(StationResponse.class);

        if (station == null) {
            return null;
        }

        // Increase available slot
        station.availableSlots = station.availableSlots + 1;

        // Decrease grid load by 10%
        station.currentLoad = station.currentLoad - 10;

        // Prevent negative load
        if (station.currentLoad < 0) {
            station.currentLoad = 0;
        }

        // Update station
        RestClient.create()
                .put()
                .uri(stationUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .body(station)
                .retrieve()
                .toBodilessEntity();

        // Stop session
        session.setEndTime(LocalDateTime.now());
        session.setStatus("COMPLETED");

        Session savedSession = SR.save(session);

        // Find Billing Service
        var billingInstances = DC.getInstances("Billing-service");

        if (billingInstances.isEmpty()) {
            return savedSession;
        }

        String billingUrl = billingInstances.get(0).getUri()
                + "/api/billing";

        BillingRequest billing = new BillingRequest();

        billing.userId = savedSession.getUserId();
        billing.sessionId = savedSession.getId();
        billing.energyConsumed = savedSession.getEnergyConsumed();
        billing.ratePerUnit = 12;

        // Send billing request
        RestClient.create()
                .post()
                .uri(billingUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .body(billing)
                .retrieve()
                .toBodilessEntity();

        return savedSession;
    }

    // Update energy consumption during active session
    public Session updateEnergy(Long id, double energy) {

        Session session = SR.findById(id).orElse(null);

        if (session == null) {
            return null;
        }

        if (!"ACTIVE".equals(session.getStatus())) {
            return session;
        }

        session.setEnergyConsumed(energy);

        return SR.save(session);
    }

    public List<Session> getAllSessions() {
        return SR.findAll();
    }

    public Session getSessionById(Long id) {
        return SR.findById(id).orElse(null);
    }

    static class StationResponse {

        Long id;
        String name;
        String location;
        int totalSlots;
        int availableSlots;
        String status;
        double currentLoad;
        double maxLoad;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public int getTotalSlots() {
            return totalSlots;
        }

        public void setTotalSlots(int totalSlots) {
            this.totalSlots = totalSlots;
        }

        public int getAvailableSlots() {
            return availableSlots;
        }

        public void setAvailableSlots(int availableSlots) {
            this.availableSlots = availableSlots;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public double getCurrentLoad() {
            return currentLoad;
        }

        public void setCurrentLoad(double currentLoad) {
            this.currentLoad = currentLoad;
        }

        public double getMaxLoad() {
            return maxLoad;
        }

        public void setMaxLoad(double maxLoad) {
            this.maxLoad = maxLoad;
        }
    }

    static class BillingRequest {

        Long userId;
        Long sessionId;
        double energyConsumed;
        double ratePerUnit;

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public Long getSessionId() {
            return sessionId;
        }

        public void setSessionId(Long sessionId) {
            this.sessionId = sessionId;
        }

        public double getEnergyConsumed() {
            return energyConsumed;
        }

        public void setEnergyConsumed(double energyConsumed) {
            this.energyConsumed = energyConsumed;
        }

        public double getRatePerUnit() {
            return ratePerUnit;
        }

        public void setRatePerUnit(double ratePerUnit) {
            this.ratePerUnit = ratePerUnit;
        }
    }
}