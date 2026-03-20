package presentation.viewmodels;

public record PlanetListItem(
    int id,
    String name,
    String climateDescription,
    double distanceFromStarAu,
    boolean hasAtmosphere,
    boolean hasLife
) {
}
