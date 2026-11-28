package soa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.entity.Session;
import soa.service.SessionService;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    SessionService SS;

    public SessionController(SessionService SS) {
        this.SS = SS;
    }

    @PostMapping("/start")
    public Session startSession(@RequestBody Session session) {
        return SS.startSession(session);
    }

    @PutMapping("/stop/{id}")
    public Session stopSession(@PathVariable Long id) {
        return SS.stopSession(id);
    }
    @PutMapping("/energy/{id}")
    public Session updateEnergy(@PathVariable Long id, @RequestBody double energy) {
        return SS.updateEnergy(id, energy);
    }

    @GetMapping
    public List<Session> getAllSessions() {
        return SS.getAllSessions();
    }

    @GetMapping("/{id}")
    public Session getSession(@PathVariable Long id) {
        return SS.getSessionById(id);
    }
}