package persistence.interfaces;

import business.requests.CreatePlanetRequest;
import entities.Planet;

import java.util.List;
import java.util.Optional;

public interface PlanetDAO {
    void add(Planet planet);

    void update(Planet planet);

    void delete(int planetId);

    List<Planet> getAll(Optional<String> nameQuery);

    Optional<Planet> getById(int planetId);
}
