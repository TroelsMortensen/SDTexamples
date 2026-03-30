package persistence.filebased.dao;

import business.requests.CreatePlanetRequest;
import entities.Planet;
import persistence.filebased.uow.FileUnitOfWork;
import persistence.interfaces.PlanetDAO;

import java.util.List;
import java.util.Optional;

public class FilePlanetDAO implements PlanetDAO
{
    private final FileUnitOfWork unitOfWork;

    public FilePlanetDAO(FileUnitOfWork unitOfWork) {
        this.unitOfWork = unitOfWork;
    }

    @Override
    public void add(Planet planet) {
        List<Planet> planets = unitOfWork.getPlanets();
        int nextId = getNextId(planets);
        planet.setId(nextId);
        planets.add(planet);
    }

    @Override
    public void update(Planet planet) {
        List<Planet> planets = unitOfWork.getPlanets();
        for (int i = 0; i < planets.size(); i++) {
            Planet existing = planets.get(i);
            if (existing.id() == planet.id()) {
                planets.set(i, planet);
                return;
            }
        }

        throw new IllegalArgumentException("Planet with ID " + planet.id() + " not found");
    }

    @Override
    public void delete(int planetId) {
        List<Planet> planets = unitOfWork.getPlanets();
        for (int i = 0; i < planets.size(); i++) {
            Planet existing = planets.get(i);
            if (existing.id() == planetId) {
                planets.remove(i);
                return;
            }
        }

        throw new IllegalArgumentException("Planet with ID " + planetId + " not found");
    }

    @Override
    public List<Planet> getAll(Optional<String> nameQuery) {
        List<Planet> planets = unitOfWork.getPlanets();
        String query = nameQuery.map(String::trim).map(String::toLowerCase).orElse("");
        if (query.isEmpty()) {
            return List.copyOf(planets);
        }

        return planets.stream()
            .filter(planet -> planet.name().toLowerCase().contains(query))
            .toList();
    }

    @Override
    public Optional<Planet> getById(int planetId) {
        List<Planet> planets = unitOfWork.getPlanets();
        return planets.stream()
                .filter(planet -> planet.id() == planetId)
                .findFirst();
    }

    private int getNextId(List<Planet> planets) {
        return planets.stream()
            .mapToInt(Planet::id)
            .max()
            .orElse(0) + 1;
    }
}
