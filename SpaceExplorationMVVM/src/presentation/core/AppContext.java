package presentation.core;

import business.services.ExplorerService;
import business.services.PlanetService;
import persistence.interfaces.ExplorerDAO;
import persistence.filebased.dao.FileExplorerDAO;
import persistence.filebased.dao.FilePlanetDAO;
import persistence.interfaces.PlanetDAO;
import persistence.filebased.uow.FileUnitOfWork;
import persistence.interfaces.UnitOfWork;
import presentation.viewmodels.AddExplorerViewModel;
import presentation.viewmodels.AddPlanetViewModel;
import presentation.viewmodels.ListExplorersViewModel;
import presentation.viewmodels.ListPlanetsViewModel;
import presentation.viewmodels.ShowExplorerViewModel;
import presentation.viewmodels.ShowPlanetViewModel;

public class AppContext
{
    private static AppContext instance;

    private AppContext()
    {
        // Intentionally empty. Object graph is created per request.
    }

    public static AppContext getInstance()
    {
        if (instance == null)
        {
            instance = new AppContext();
        }
        return instance;
    }

    public AddPlanetViewModel getAddPlanetViewModel()
    {
        return createAddPlanetViewModel();
    }

    public ListPlanetsViewModel getListPlanetsViewModel()
    {
        return createListPlanetsViewModel();
    }

    public ShowPlanetViewModel getShowPlanetViewModel()
    {
        return createShowPlanetViewModel();
    }

    public AddExplorerViewModel getAddExplorerViewModel()
    {
        return createAddExplorerViewModel();
    }

    public ListExplorersViewModel getListExplorersViewModel()
    {
        return createListExplorersViewModel();
    }

    public ShowExplorerViewModel getShowExplorerViewModel()
    {
        return createShowExplorerViewModel();
    }

    private AddPlanetViewModel createAddPlanetViewModel()
    {
        return new AddPlanetViewModel(createPlanetService());
    }

    private ListPlanetsViewModel createListPlanetsViewModel()
    {
        return new ListPlanetsViewModel();
    }

    private ShowPlanetViewModel createShowPlanetViewModel()
    {
        return new ShowPlanetViewModel();
    }

    private AddExplorerViewModel createAddExplorerViewModel()
    {
        return new AddExplorerViewModel(createExplorerService());
    }

    private ListExplorersViewModel createListExplorersViewModel()
    {
        return new ListExplorersViewModel();
    }

    private ShowExplorerViewModel createShowExplorerViewModel()
    {
        return new ShowExplorerViewModel();
    }

    private PlanetService createPlanetService()
    {
        UnitOfWork unitOfWork = createUnitOfWork();
        return new PlanetService(createPlanetDAO(unitOfWork), unitOfWork);
    }

    private ExplorerService createExplorerService()
    {
        UnitOfWork unitOfWork = createUnitOfWork();
        ExplorerDAO explorerDAO = createExplorerDAO(unitOfWork);
        PlanetDAO planetDAO = createPlanetDAO(unitOfWork);
        return new ExplorerService(explorerDAO, planetDAO, unitOfWork);
    }


    private PlanetDAO createPlanetDAO(UnitOfWork unitOfWork)
    {
        return new FilePlanetDAO((FileUnitOfWork) unitOfWork);
    }

    private ExplorerDAO createExplorerDAO(UnitOfWork unitOfWork)
    {
        return new FileExplorerDAO((FileUnitOfWork) unitOfWork);
    }

    private UnitOfWork createUnitOfWork()
    {
        return new FileUnitOfWork("data");
    }
}
