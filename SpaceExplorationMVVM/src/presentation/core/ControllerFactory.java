package presentation.core;

import javafx.util.Callback;
import presentation.controllers.AddExplorerController;
import presentation.controllers.AddPlanetController;
import presentation.controllers.ExplorerMenuController;
import presentation.controllers.ListExplorersController;
import presentation.controllers.ListPlanetsController;
import presentation.controllers.MainViewController;
import presentation.controllers.PlanetMenuController;
import presentation.controllers.ShowExplorerController;
import presentation.controllers.ShowPlanetController;

public class ControllerFactory implements Callback<Class<?>, Object> {
    private final AppContext context;

    public ControllerFactory(AppContext context) {
        this.context = context;
    }

    @Override
    public Object call(Class<?> controllerType) {
        if (controllerType == MainViewController.class) {
            return new MainViewController();
        }
        if (controllerType == PlanetMenuController.class) {
            return new PlanetMenuController();
        }
        if (controllerType == ExplorerMenuController.class) {
            return new ExplorerMenuController();
        }
        if (controllerType == AddPlanetController.class) {
            return new AddPlanetController(context.getAddPlanetViewModel());
        }
        if (controllerType == ListPlanetsController.class) {
            return new ListPlanetsController(context.getListPlanetsViewModel());
        }
        if (controllerType == ShowPlanetController.class) {
            return new ShowPlanetController(context.getShowPlanetViewModel());
        }
        if (controllerType == AddExplorerController.class) {
            return new AddExplorerController(context.getAddExplorerViewModel());
        }
        if (controllerType == ListExplorersController.class) {
            return new ListExplorersController(context.getListExplorersViewModel());
        }
        if (controllerType == ShowExplorerController.class) {
            return new ShowExplorerController(context.getShowExplorerViewModel());
        }
        throw new RuntimeException("Controller not supported: " + controllerType.getSimpleName());
    }
}
