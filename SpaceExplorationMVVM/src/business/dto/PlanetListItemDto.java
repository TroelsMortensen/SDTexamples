package business.dto;

public record PlanetListItemDto(
    int id,
    String name,
    String climateDescription,
    double distanceFromStarAu,
    boolean hasAtmosphere,
    boolean hasLife
) {
}
