package entities;

public final class Explorer
{
    private int id;
    private String name;
    private Integer currentPlanetId; // TODO update to Optional<Integer>

    public Explorer(String name, Integer currentPlanetId)
    {
        this(0, name, currentPlanetId);
    }

    public Explorer(int id, String name, Integer currentPlanetId)
    {
        this.id = id;
        this.name = name;
        this.currentPlanetId = currentPlanetId;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int id()
    {
        return id;
    }

    public String name()
    {
        return name;
    }

    public int currentPlanetId()
    {
        return currentPlanetId;
    }

    @Override
    public String toString()
    {
        return "Explorer[" + "id=" + id + ", " + "name=" + name + ", " + "currentPlanetId=" + currentPlanetId + ']';
    }

}
