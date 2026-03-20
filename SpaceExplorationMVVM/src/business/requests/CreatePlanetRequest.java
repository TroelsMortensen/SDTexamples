package business.requests;

public record CreatePlanetRequest(
    String name,
    String climateDescription,
    double distanceFromStarAu,
    boolean hasAtmosphere,
    boolean hasLife
) {
}
