package persistence.interfaces;

import business.requests.CreateExplorerRequest;
import entities.Explorer;

import java.util.List;
import java.util.Optional;

public interface ExplorerDAO {
    void add(Explorer explorer);

    void update(Explorer explorer);

    void delete(int explorerId);

    List<Explorer> getAll();

    Optional<Explorer> getById(int explorerId);
}
