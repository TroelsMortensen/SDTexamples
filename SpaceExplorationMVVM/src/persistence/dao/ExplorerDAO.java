package persistence.dao;

import business.requests.CreateExplorerRequest;

public interface ExplorerDAO {
    void add(CreateExplorerRequest request);

    void update(int explorerId, CreateExplorerRequest request);

    void delete(int explorerId);
}
