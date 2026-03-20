package business.services;

import business.requests.CreatePlanetRequest;
import persistence.dao.PlanetDAO;
import persistence.uow.UnitOfWork;

public class PlanetService {
    private final PlanetDAO planetDAO;
    private final UnitOfWork unitOfWork;

    public PlanetService(PlanetDAO planetDAO, UnitOfWork unitOfWork) {
        this.planetDAO = planetDAO;
        this.unitOfWork = unitOfWork;
    }

    public void createPlanet(CreatePlanetRequest request) {
        // Intentionally empty for scaffold.
    }
}
