package soa.service;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GatewayService {

    DiscoveryClient DC;

    public GatewayService(DiscoveryClient DC) {
        this.DC = DC;
    }

    // =========================
    // LOGIN USER
    // =========================
    public String loginUser(String body) {

        var instances = DC.getInstances("User-service");

        if (instances.isEmpty()) {
            return "User-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/users/login";

        return RestClient.create()
                .post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // GET USERS
    // =========================
    public String getUsers(String authorization) {

        var instances = DC.getInstances("User-service");

        if (instances.isEmpty()) {
            return "User-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/users";

        return RestClient.create()
                .get()
                .uri(url)
                .header("Authorization", authorization)
                .retrieve()
                .body(String.class);
    }
    public String getUserById(Long id, String authorization) {

        var instances = DC.getInstances("User-service");

        if (instances.isEmpty()) {
            return "User-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/users/" + id;

        return RestClient.create()
                .get()
                .uri(url)
                .header("Authorization", authorization)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // GET STATIONS
    // =========================
    public String getStations() {

        var instances = DC.getInstances("Station-service");

        if (instances.isEmpty()) {
            return "Station-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/stations";

        return RestClient.create()
                .get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // GET SESSIONS
    // =========================
    public String getSessions() {

        var instances = DC.getInstances("Session-service");

        if (instances.isEmpty()) {
            return "Session-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/sessions";

        return RestClient.create()
                .get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // GET BILLING
    // =========================
    public String getBilling() {

        var instances = DC.getInstances("Billing-service");

        if (instances.isEmpty()) {
            return "Billing-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/billing";

        return RestClient.create()
                .get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // GET BILLING BY ID
    // =========================
    public String getBillingById(Long id) {

        var instances = DC.getInstances("Billing-service");

        if (instances.isEmpty()) {
            return "Billing-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/billing/" + id;

        return RestClient.create()
                .get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // REGISTER USER
    // =========================
    public String registerUser(String body) {

        var instances = DC.getInstances("User-service");

        if (instances.isEmpty()) {
            return "User-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/users/register";

        return RestClient.create()
                .post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // ADD STATION
    // =========================
    public String addStation(String body) {

        var instances = DC.getInstances("Station-service");

        if (instances.isEmpty()) {
            return "Station-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/stations";

        return RestClient.create()
                .post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // START SESSION
    // =========================
    public String startSession(String body) {

        var instances = DC.getInstances("Session-service");

        if (instances.isEmpty()) {
            return "Session-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/sessions/start";

        return RestClient.create()
                .post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // GENERATE BILL
    // =========================
    public String generateBill(String body) {

        var instances = DC.getInstances("Billing-service");

        if (instances.isEmpty()) {
            return "Billing-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/billing";

        return RestClient.create()
                .post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // UPDATE STATION
    // =========================
    public String updateStation(Long id, String body) {

        var instances = DC.getInstances("Station-service");

        if (instances.isEmpty()) {
            return "Station-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/stations/" + id;

        return RestClient.create()
                .put()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // STOP SESSION
    // =========================
    public String stopSession(Long id) {

        var instances = DC.getInstances("Session-service");

        if (instances.isEmpty()) {
            return "Session-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/sessions/stop/" + id;

        return RestClient.create()
                .put()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    // =========================
    // DELETE STATION
    // =========================
    public String deleteStation(Long id) {

        var instances = DC.getInstances("Station-service");

        if (instances.isEmpty()) {
            return "Station-service is not available";
        }

        String url = instances.get(0).getUri()
                + "/api/stations/" + id;

        RestClient.create()
                .delete()
                .uri(url)
                .retrieve()
                .toBodilessEntity();

        return "Station deleted successfully";
    }
}