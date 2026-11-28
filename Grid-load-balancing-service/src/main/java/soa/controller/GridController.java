package soa.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import soa.entity.Grid;
import soa.service.GridService;

@RestController
@RequestMapping("/api/grid")
public class GridController {

    private final GridService gridService;

    public GridController(GridService gridService) {
        this.gridService = gridService;
    }

    // Create grid
    @PostMapping
    public Grid createGrid(@RequestBody Grid grid) {
        return gridService.createGrid(grid);
    }

    // Get all grids
    @GetMapping
    public List<Grid> getAllGrids() {
        return gridService.getAllGrids();
    }

    // Get grid by ID
    @GetMapping("/{id}")
    public ResponseEntity<Grid> getGridById(@PathVariable Long id) {

        Grid grid = gridService.getGridById(id);

        if (grid == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(grid);
    }

    // Allocate load
    @PutMapping("/{id}/allocate")
    public ResponseEntity<Grid> allocateLoad(
            @PathVariable Long id,
            @RequestParam double load) {

        Grid grid = gridService.allocateLoad(id, load);

        if (grid == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(grid);
    }

    // Release load
    @PutMapping("/{id}/release")
    public ResponseEntity<Grid> releaseLoad(
            @PathVariable Long id,
            @RequestParam double load) {

        Grid grid = gridService.releaseLoad(id, load);

        if (grid == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(grid);
    }
}