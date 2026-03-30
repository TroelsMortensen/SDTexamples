package persistence.filebased.dao;

import business.requests.CreateExplorerRequest;
import entities.Explorer;
import persistence.filebased.uow.FileUnitOfWork;
import persistence.interfaces.ExplorerDAO;

import java.util.List;
import java.util.Optional;

public class FileExplorerDAO implements ExplorerDAO
{
    private final FileUnitOfWork unitOfWork;

    public FileExplorerDAO(FileUnitOfWork unitOfWork)
    {
        this.unitOfWork = unitOfWork;
    }

    @Override
    public void add(Explorer explorer)
    {
        List<Explorer> explorers = unitOfWork.getExplorers();
        int nextId = getNextId(explorers);
        explorer.setId(nextId);
        explorers.add(explorer);
    }

    @Override
    public void update(Explorer explorer)
    {
        List<Explorer> explorers = unitOfWork.getExplorers();
        for (int i = 0; i < explorers.size(); i++)
        {
            Explorer existing = explorers.get(i);
            if (existing.id() == explorer.id())
            {
                explorers.set(i, explorer);
                return;
            }
        }

        throw new IllegalArgumentException("Explorer with ID " + explorer.id() + " not found");
    }

    @Override
    public void delete(int explorerId)
    {
        List<Explorer> explorers = unitOfWork.getExplorers();
        for (int i = 0; i < explorers.size(); i++)
        {
            Explorer existing = explorers.get(i);
            if (existing.id() == explorerId)
            {
                explorers.remove(i);
                return;
            }
        }

        throw new IllegalArgumentException("Explorer with ID " + explorerId + " not found");
    }

    @Override
    public List<Explorer> getAll()
    {
        return List.copyOf(unitOfWork.getExplorers());
    }

    @Override
    public Optional<Explorer> getById(int explorerId)
    {
        List<Explorer> explorers = unitOfWork.getExplorers();
        return explorers.stream()
            .filter(explorer -> explorer.id() == explorerId)
            .findFirst();
    }

    private int getNextId(List<Explorer> explorers)
    {
        return explorers.stream()
            .mapToInt(Explorer::id)
            .max()
            .orElse(0) + 1;
    }
}
