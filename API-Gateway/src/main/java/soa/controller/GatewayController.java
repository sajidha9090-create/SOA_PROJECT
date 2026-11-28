package soa.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.service.GatewayService;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    GatewayService GS;

    public GatewayController(GatewayService GS) {
        this.GS = GS;
    }

    // LOGIN - generate JWT through Gateway
    @PostMapping("/users/login")
    public String loginUser(@RequestBody String body) {
        return GS.loginUser(body);
    }

    // USERS
    @GetMapping("/users")
    public String getUsers(
            @RequestHeader("Authorization") String authorization) {

        return GS.getUsers(authorization);
    }

    // STATIONS
    @GetMapping("/stations")
    public String getStations() {
        return GS.getStations();
    }

    // SESSIONS
    @GetMapping("/sessions")
    public String getSessions() {
        return GS.getSessions();
    }

    // BILLING
    @GetMapping("/billing")
    public String getBilling() {
        return GS.getBilling();
    }

    @GetMapping("/billing/{id}")
    public String getBillingById(@PathVariable Long id) {
        return GS.getBillingById(id);
    }
    @GetMapping("/users/{id}")
    public String getUserById(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authorization) {

        return GS.getUserById(id, authorization);
    }

    // POST
    @PostMapping("/users/register")
    public String registerUser(@RequestBody String body) {
        return GS.registerUser(body);
    }

    @PostMapping("/stations")
    public String addStation(@RequestBody String body) {
        return GS.addStation(body);
    }

    @PostMapping("/sessions/start")
    public String startSession(@RequestBody String body) {
        return GS.startSession(body);
    }

    @PostMapping("/billing")
    public String generateBill(@RequestBody String body) {
        return GS.generateBill(body);
    }

    // PUT
    @PutMapping("/stations/{id}")
    public String updateStation(
            @PathVariable Long id,
            @RequestBody String body) {

        return GS.updateStation(id, body);
    }

    @PutMapping("/sessions/stop/{id}")
    public String stopSession(@PathVariable Long id) {
        return GS.stopSession(id);
    }

    // DELETE
    @DeleteMapping("/stations/{id}")
    public String deleteStation(@PathVariable Long id) {
        return GS.deleteStation(id);
    }
}