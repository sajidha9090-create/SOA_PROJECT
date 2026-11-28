package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import soa.entity.Grid;
import soa.repository.GridRepository;

@Service
public class GridService {

    private final GridRepository gridRepository;

    public GridService(GridRepository gridRepository) {
        this.gridRepository = gridRepository;
    }

    // Create grid
    public Grid createGrid(Grid grid) {
        return gridRepository.save(grid);
    }

    // Get all grids
    public List<Grid> getAllGrids() {
        return gridRepository.findAll();
    }

    // Get grid by ID
    public Grid getGridById(Long id) {
        return gridRepository.findById(id).orElse(null);
    }

    // Allocate load
    public Grid allocateLoad(Long id, double load) {

        Grid grid = getGridById(id);

        if (grid == null || load <= 0) {
            return null;
        }

        if (grid.getCurrentLoad() + load > grid.getMaxCapacity()) {
            return null;
        }

        grid.setCurrentLoad(grid.getCurrentLoad() + load);

        return gridRepository.save(grid);
    }

    // Release load
    public Grid releaseLoad(Long id, double load) {

        Grid grid = getGridById(id);

        if (grid == null || load <= 0) {
            return null;
        }

        grid.setCurrentLoad(
            Math.max(0, grid.getCurrentLoad() - load)
        );

        return gridRepository.save(grid);
    }
}