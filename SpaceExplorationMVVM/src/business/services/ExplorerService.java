package business.services;

import business.requests.CreateExplorerRequest;
import persistence.dao.ExplorerDAO;
import persistence.uow.UnitOfWork;

public class ExplorerService {
    private final ExplorerDAO explorerDAO;
    private final UnitOfWork unitOfWork;

    public ExplorerService(ExplorerDAO explorerDAO, UnitOfWork unitOfWork) {
        this.explorerDAO = explorerDAO;
        this.unitOfWork = unitOfWork;
    }

    public void createExplorer(CreateExplorerRequest request) {
        // Intentionally empty for scaffold.
    }
}
