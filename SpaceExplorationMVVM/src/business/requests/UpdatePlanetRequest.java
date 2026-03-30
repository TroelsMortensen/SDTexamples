package business.requests;

public record UpdatePlanetRequest(
    int planetId,
    String name,
    String climateDescription,
    double distanceFromStarAu,
    boolean hasAtmosphere,
    boolean hasLife
) {
}
