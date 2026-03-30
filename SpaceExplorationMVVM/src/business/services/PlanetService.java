package business.services;

import business.dto.PlanetDetailsDto;
import business.dto.PlanetListItemDto;
import business.requests.CreatePlanetRequest;
import business.requests.UpdatePlanetRequest;
import entities.Planet;
import persistence.interfaces.PlanetDAO;
import persistence.interfaces.UnitOfWork;

import java.util.List;
import java.util.Optional;

public class PlanetService {
    private final PlanetDAO planetDAO;
    private final UnitOfWork unitOfWork;

    public PlanetService(PlanetDAO planetDAO, UnitOfWork unitOfWork) {
        this.planetDAO = planetDAO;
        this.unitOfWork = unitOfWork;
    }

    public void createPlanet(CreatePlanetRequest request) {
        unitOfWork.beginTransaction();
        try {
            validateCreatePlanetRequest(request);
            String trimmedName = request.name().trim();
            String trimmedClimateDescription = request.climateDescription().trim();
            if (isPlanetNameTaken(trimmedName)) {
                throw new IllegalArgumentException("Planet name is already taken: " + trimmedName);
            }
            planetDAO.add(new Planet(trimmedName, trimmedClimateDescription, request.distanceFromStarAu(), request.hasAtmosphere(), request.hasLife()));
            unitOfWork.commit();
        } catch (Exception e) {
            unitOfWork.rollback();
            throw e;
        }
    }

    public void updatePlanet(UpdatePlanetRequest request) {
        unitOfWork.beginTransaction();
        try {
            validateUpdatePlanetRequest(request);
            int planetId = request.planetId();
            String trimmedName = request.name().trim();
            String trimmedClimateDescription = request.climateDescription().trim();

            if (planetDAO.getById(planetId).isEmpty()) {
                throw new IllegalArgumentException("Planet with ID " + planetId + " not found.");
            }
            if (isPlanetNameTakenByAnotherPlanet(planetId, trimmedName)) {
                throw new IllegalArgumentException("Planet name is already taken by another planet: " + trimmedName);
            }

            planetDAO.update(toPlanet(request, trimmedName, trimmedClimateDescription));
            unitOfWork.commit();
        } catch (Exception e) {
            unitOfWork.rollback();
            throw e;
        }
    }

    public void deletePlanet(int planetId) {
        unitOfWork.beginTransaction();
        try {
            planetDAO.delete(planetId);
            unitOfWork.commit();
        } catch (Exception e) {
            unitOfWork.rollback();
            throw e;
        }
    }

    public List<PlanetListItemDto> listPlanets() {
        return planetDAO.getAll(Optional.empty()).stream()
            .map(this::toPlanetListItemDto)
            .toList();
    }

    public Optional<PlanetDetailsDto> getPlanetDetails(int planetId) {
        return planetDAO.getById(planetId).map(this::toPlanetDetailsDto);
    }

    private Planet toPlanet(int id, String trimmedName, String trimmedClimateDescription, CreatePlanetRequest request) {
        return new Planet(
            id,
            trimmedName,
            trimmedClimateDescription,
            request.distanceFromStarAu(),
            request.hasAtmosphere(),
            request.hasLife()
        );
    }

    private Planet toPlanet(int id, CreatePlanetRequest request) {
        return toPlanet(
            id,
            request.name().trim(),
            request.climateDescription().trim(),
            request
        );
    }

    private Planet toPlanet(UpdatePlanetRequest request, String trimmedName, String trimmedClimateDescription) {
        return new Planet(
            request.planetId(),
            trimmedName,
            trimmedClimateDescription,
            request.distanceFromStarAu(),
            request.hasAtmosphere(),
            request.hasLife()
        );
    }

    private boolean isPlanetNameTaken(String trimmedName) {
        return planetDAO.getAll(Optional.empty()).stream()
            .anyMatch(existing -> existing.name().trim().equals(trimmedName));
    }

    private boolean isPlanetNameTakenByAnotherPlanet(int planetId, String trimmedName) {
        return planetDAO.getAll(Optional.empty()).stream()
            .anyMatch(existing -> existing.id() != planetId && existing.name().trim().equals(trimmedName));
    }

    private void validateCreatePlanetRequest(CreatePlanetRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null.");
        }

        String name = request.name();
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Planet name cannot be blank.");
        }

        String climateDescription = request.climateDescription();
        if (climateDescription == null || climateDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Climate description cannot be blank.");
        }

        double distance = request.distanceFromStarAu();
        if (!Double.isFinite(distance) || distance < 0.0) {
            throw new IllegalArgumentException("Distance must be a finite non-negative number.");
        }
    }

    private void validateUpdatePlanetRequest(UpdatePlanetRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null.");
        }
        if (request.planetId() <= 0) {
            throw new IllegalArgumentException("Planet id must be a positive number.");
        }

        String name = request.name();
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Planet name cannot be blank.");
        }

        String climateDescription = request.climateDescription();
        if (climateDescription == null || climateDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Climate description cannot be blank.");
        }

        double distance = request.distanceFromStarAu();
        if (!Double.isFinite(distance) || distance < 0.0) {
            throw new IllegalArgumentException("Distance must be a finite non-negative number.");
        }
    }

    private PlanetListItemDto toPlanetListItemDto(Planet planet) {
        return new PlanetListItemDto(
            planet.id(),
            planet.name(),
            planet.climateDescription(),
            planet.distanceFromStarAu(),
            planet.hasAtmosphere(),
            planet.hasLife()
        );
    }

    private PlanetDetailsDto toPlanetDetailsDto(Planet planet) {
        return new PlanetDetailsDto(
            planet.id(),
            planet.name(),
            planet.climateDescription(),
            planet.distanceFromStarAu(),
            planet.hasAtmosphere(),
            planet.hasLife()
        );
    }
}
