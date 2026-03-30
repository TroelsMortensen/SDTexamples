package persistence.filebased.psvutility;

import entities.Explorer;
import entities.Planet;

public final class PSVConverter {
    private PSVConverter() {
    }

    public static String toPSV(Planet planet) {
        return String.format(
            "%d|%s|%s|%s|%s|%s",
            planet.id(),
            planet.name(),
            planet.climateDescription(),
            planet.distanceFromStarAu(),
            planet.hasAtmosphere(),
            planet.hasLife()
        );
    }

    public static Planet planetFromPSV(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid planet PSV format: " + line);
        }

        return new Planet(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            Double.parseDouble(parts[3]),
            Boolean.parseBoolean(parts[4]),
            Boolean.parseBoolean(parts[5])
        );
    }

    public static String toPSV(Explorer explorer) {
        return String.format(
            "%d|%s|%d",
            explorer.id(),
            explorer.name(),
            explorer.currentPlanetId()
        );
    }

    public static Explorer explorerFromPSV(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid explorer PSV format: " + line);
        }

        return new Explorer(
            Integer.parseInt(parts[0]),
            parts[1],
            Integer.parseInt(parts[2])
        );
    }
}
