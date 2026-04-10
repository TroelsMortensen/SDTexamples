package business.services;

import business.dto.ExplorerDetailsDto;
import business.dto.ExplorerListItemDto;
import business.requests.CreateExplorerRequest;
import entities.Explorer;
import persistence.interfaces.ExplorerDAO;
import persistence.interfaces.PlanetDAO;
import persistence.interfaces.UnitOfWork;

import java.util.List;
import java.util.Optional;

public class ExplorerService {
    private final ExplorerDAO explorerDAO;
    private final UnitOfWork unitOfWork;

    public ExplorerService(ExplorerDAO explorerDAO, PlanetDAO planetDAO, UnitOfWork unitOfWork) {
        this.explorerDAO = explorerDAO;
        this.unitOfWork = unitOfWork;
    }

    public void createExplorer(CreateExplorerRequest request) {
        unitOfWork.beginTransaction();
        try {
            validateCreateExplorerRequest(request);
            String trimmedName = request.name().trim();
            explorerDAO.add(new Explorer(trimmedName, null));
            unitOfWork.commit();
        } catch (Exception e) {
            unitOfWork.rollback();
            throw e;
        }
    }

    public void updateExplorer(int explorerId, CreateExplorerRequest request) {
        unitOfWork.beginTransaction();
        try {
            validateCreateExplorerRequest(request);
            String trimmedName = request.name().trim();
            Explorer existingExplorer = explorerDAO.getById(explorerId)
                .orElseThrow(() -> new IllegalArgumentException("Explorer with id " + explorerId + " does not exist."));
            existingExplorer.setName(trimmedName);
            explorerDAO.update(existingExplorer);
            unitOfWork.commit();
        } catch (Exception e) {
            unitOfWork.rollback();
            throw e;
        }
    }

    public void deleteExplorer(int explorerId) {
        unitOfWork.beginTransaction();
        try {
            explorerDAO.delete(explorerId);
            unitOfWork.commit();
        } catch (Exception e) {
            unitOfWork.rollback();
            throw e;
        }
    }

    public List<ExplorerListItemDto> listExplorers() {
        return explorerDAO.getAll().stream()
            .map(this::toExplorerListItemDto)
            .toList();
    }

    public Optional<ExplorerDetailsDto> getExplorerDetails(int explorerId) {
        return explorerDAO.getById(explorerId).map(this::toExplorerDetailsDto);
    }

    private void validateCreateExplorerRequest(CreateExplorerRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null.");
        }

        String name = request.name();
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Explorer name cannot be blank.");
        }
    }

    private ExplorerListItemDto toExplorerListItemDto(Explorer explorer) {
        return new ExplorerListItemDto(
            explorer.id(),
            explorer.name(),
            explorer.currentPlanetId()
        );
    }

    private ExplorerDetailsDto toExplorerDetailsDto(Explorer explorer) {
        return new ExplorerDetailsDto(
            explorer.id(),
            explorer.name(),
            explorer.currentPlanetId()
        );
    }
}
