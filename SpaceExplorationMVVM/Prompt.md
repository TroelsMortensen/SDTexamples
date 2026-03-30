Build me a small example application.

It is an example I have used before, about Space Exploration.

YOu can find the description in the markdown files from this folder: C:\MyStuff\DotNet Projects\Codelabs2\Articles\Session 20 - Application design

It is a JavaFx desktop appcliation. 

In the workspace there is a src folder for the code.

You must create a resources folder for the fxml files.

We will need fxml files, controllers, ViewModels, Service classes, a UnitOfWork, and DAO classes.

The services, UnitOfWork and DAO classes should just be empty methods with no behaviour. The focus is on the MVVM pattern.

You must follow a similar project structure to the project found here: 

Example Project: C:\MyStuff\Courses\SDT\Assignments\StockTradingGame\Solution\StockTradingGame\Assignment7-View

The app is a "Single View Application". Read the theory from the files here:
* "C:\MyStuff\DotNet Projects\Codelabs2\Articles\Session 22 - JFX Continued\011 Multiple views.md"
* "C:\MyStuff\DotNet Projects\Codelabs2\Articles\Session 22 - JFX Continued\012 Passing arguments.md"
* "C:\MyStuff\DotNet Projects\Codelabs2\Articles\Session 23 - JFX Application\004 Single view app.md"

The ViewManager must use a ControllerFactory, see the "C:\MyStuff\Courses\SDT\Assignments\StockTradingGame\Solution\StockTradingGame\Assignment7-View\src\presentation\core\ControllerFactory.java"

The ControllerFactory relies on an Application Context. Read about the Application Context in files found here:
* C:\MyStuff\DotNet Projects\Codelabs2\Articles\SDT\Design Patterns\Application Context Pattern

And see an example implementation in the example project mentioned above: "C:\MyStuff\Courses\SDT\Assignments\StockTradingGame\Solution\StockTradingGame\Assignment7-View\src\presentation\core\AppContext.java"

I need at least three different views, you must suggest a few example features.



-----



ListPlanetsController.java (48-56)
 this piece of code is doing some logic based on data in the ViewModel. That means it should be moved to the ViewModel. The method should just call a method on the view model instead. Update the code

ListExplorersController.java (44-52)
 This has the same problem, rework it.

Refactored with the same MVVM cleanup.

Updated
src/presentation/viewmodels/ListExplorersViewModel.java

Added openSelectedExplorer() containing:
selected-id lookup
null-selection validation + status message
navigation to ShowExplorer
src/presentation/controllers/ListExplorersController.java

handleViewSelectedButton() now only calls:
viewModel.openSelectedExplorer();
Also validated both files: no linter errors.

ShowExplorerController.java (35-37)
 this check here should be handled by the view model instead. If the argument is null, update an error label

I’ll move that null-check responsibility into ShowExplorerViewModel: the controller will always pass the argument through, and the ViewModel will handle null by setting an error/status message.

ShowExplorerViewModel.java
+5
-1
    public void loadById(int explorerId) {
    public void loadById(int explorerId) {    public void loadById(Integer explorerId) {        if (explorerId == null) {            statusMessage.set("No explorer was selected.");            return;
ShowExplorerController.java
+1
-3
    public void setArgument(Integer argument) {        if (argument != null) {            viewModel.loadById(argument);        }    }
        if (argument != null) {            viewModel.loadById(argument);        }    public void setArgument(Integer argument) {        viewModel.loadById(argument);    }
Done. I moved the null handling into the ViewModel.

Changes made
In src/presentation/viewmodels/ShowExplorerViewModel.java:

Changed loadById signature from int to Integer
Added null handling:
if explorerId == null, it now sets status: "No explorer was selected."
In src/presentation/controllers/ShowExplorerController.java:

Simplified setArgument to always delegate:
viewModel.loadById(argument);
Removed controller-side null check.
The status label already binds to statusMessageProperty(), so null argument now shows the error via that label as requested.

ShowPlanetController.java (42-47)
 this has the same issue

I’ll apply the same fix pattern to planet details: move null handling into ShowPlanetViewModel.loadById(...) and make the controller always delegate.

ShowPlanetViewModel.java
+5
-1
    public void loadById(int planetId) {
    public void loadById(int planetId) {    public void loadById(Integer planetId) {        if (planetId == null) {            statusMessage.set("No planet was selected.");            return;
ShowPlanetController.java
+1
-3
    public void setArgument(Integer argument) {        if (argument != null) {            viewModel.loadById(argument);        }    }
        if (argument != null) {            viewModel.loadById(argument);        }    public void setArgument(Integer argument) {        viewModel.loadById(argument);    }
Fixed with the same MVVM pattern.

Changes made
src/presentation/viewmodels/ShowPlanetViewModel.java

Changed loadById to accept Integer (not primitive int)
Added null handling in ViewModel:
if planetId == null, it sets status to "No planet was selected."
src/presentation/controllers/ShowPlanetController.java

setArgument now always delegates:
viewModel.loadById(argument);
Removed controller-side null check
No linter errors after this update.