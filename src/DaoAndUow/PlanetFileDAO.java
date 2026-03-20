//package DaoAndUow;
//
//public class PlanetFileDAO
//{
//    private static int nextId = 0;
//
//    private final FileUnitOfWork uow;
//
//    public PlanetFileDAO(FileUnitOfWork uow)
//    {
//        this.uow = uow;
//        calculateNextId();
//    }
//
//    @Override
//    public void create(Planet planet)
//    {
//        planet.setId(nextId++);
//        uow.getPlanets().add(planet);
//    }
//
//    @Override
//    public void update(Planet planet)
//    {
//        // get the planets from uow
//        // either remove-then-add
//        // or find the correct planet by id
//        // and update all fields
//    }
//
//    @Override
//    public ...? getById(int id)
//    {
//        // get planets from uow
//        // loop through list to find planet
//        // What do to if not found?
//        // - return null
//        // - throw exception
//        // - use Optional
//    }
//
//    @Override
//    public List<Planet> getAll()
//    {
//        // just return the list from uow
//        // challenge: make copies, just in case
//    }
//
//    @Override
//    public void delete(int id)
//    {
//        // get list from uow
//        // remove entity from list
//    }
//
//    private void calculateNextId()
//    {
//        // if the id is not 0, just return. This method has run
//        // get the planets from the uow
//        // find the largest id
//        // set that to the field variable
//    }
//}
//
////public interface PlanetDAO
////{
////    void create(Planet planet);
////
////    void update(Planet planet);
////
////    Optional<Planet> getById(int id);
////
////    List<Planet> getAll();
////
////    void delete(int id);
////}