//package DaoAndUow;
//
//public class FileUnitOfWork implements UnitOfWork
//{
//    private final String directoryPath;
//
//    private List<Planet> planets;
//    private List<Alien> aliens;
//    private List<Explorer> explorers;
//    private List<Encounter> encounters;
//
//    public FileUnitOfWork(String directoryPath)
//    {
//        this.directoryPath = directoryPath;
//        ensureFilesExist(
//            getPlanetFilePath(),
//            getAlienFilePath(),
//            getExplorerFilePath(),
//            getEncounterFilePath()
//        );
//    }
//
//    @Override
//    public void beginTransaction()
//    {
//        resetLists();
//    }
//
//    @Override
//    public void commit()
//    {
//        if (planets != null)
//        {
//            // write planets list to file
//        }
//        if (aliens != null)
//        {
//            // write aliens list to file
//        }
//        if (explorers != null)
//        {
//            // write explorers list to file
//        }
//        if (encounters != null)
//        {
//            // write encounters to file
//        }
//
//        resetLists();
//    }
//
//    @Override
//    public void rollback()
//    {
//        resetLists();
//    }
//
//    public List<Planet> getPlanets()
//    {
//        if (planets == null)
//        {
//            planets = loadPlanetsFromFile();
//        }
//        return planets;
//    }
//
//    private List<Planet> loadPlanetsFromFile()
//    {
//        List<String> lines = Files.readAllLines(Paths.get(getPlanetFilePath()));
//        List<Planet> result = new ArrayList<>();
//
//        // convert lines to planets
//
//        return result;
//    }
//
//    private String getPlanetFilePath()
//    {
//        return directoryPath + "planets.txt";
//    }
//}