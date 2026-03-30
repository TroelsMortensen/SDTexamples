package entities;

public final class Planet
{
    private int id;
    private String name;
    private String climateDescription;
    private double distanceFromStarAu;
    private boolean hasAtmosphere;
    private boolean hasLife;

    public Planet(String name, String climateDescription, double distanceFromStarAu, boolean hasAtmosphere,
        boolean hasLife)
    {
        this(0, name, climateDescription, distanceFromStarAu, hasAtmosphere, hasLife);
    }

    public Planet(int id, String name, String climateDescription, double distanceFromStarAu, boolean hasAtmosphere,
        boolean hasLife)
    {
        this.id = id;
        this.name = name;
        this.climateDescription = climateDescription;
        this.distanceFromStarAu = distanceFromStarAu;
        this.hasAtmosphere = hasAtmosphere;
        this.hasLife = hasLife;
    }

    public int id()
    {
        return id;
    }

    public String name()
    {
        return name;
    }

    public String climateDescription()
    {
        return climateDescription;
    }

    public double distanceFromStarAu()
    {
        return distanceFromStarAu;
    }

    public boolean hasAtmosphere()
    {
        return hasAtmosphere;
    }

    public boolean hasLife()
    {
        return hasLife;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setClimateDescription(String climateDescription)
    {
        this.climateDescription = climateDescription;
    }

    public void setDistanceFromStarAu(double distanceFromStarAu)
    {
        this.distanceFromStarAu = distanceFromStarAu;
    }

    public void setHasAtmosphere(boolean hasAtmosphere)
    {
        this.hasAtmosphere = hasAtmosphere;
    }

    public void setHasLife(boolean hasLife)
    {
        this.hasLife = hasLife;
    }
}
