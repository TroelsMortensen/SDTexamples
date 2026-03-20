import javafx.application.Application;
import javafx.stage.Stage;
import presentation.core.AppContext;
import presentation.core.ViewManager;

public class RunApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        AppContext context = AppContext.getInstance();
        ViewManager.init(primaryStage, "MainView", context);
        ViewManager.showView("Home");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
