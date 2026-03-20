package business.requests;

public record CreateExplorerRequest(
    String name,
    String currentPlanetName
) {
}
