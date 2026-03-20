package persistence.dao;

import business.requests.CreatePlanetRequest;

public interface PlanetDAO {
    void add(CreatePlanetRequest request);

    void update(int planetId, CreatePlanetRequest request);

    void delete(int planetId);
}
