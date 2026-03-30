package business.dto;

public record PlanetDetailsDto(
    int id,
    String name,
    String climateDescription,
    double distanceFromStarAu,
    boolean hasAtmosphere,
    boolean hasLife
) {
}
