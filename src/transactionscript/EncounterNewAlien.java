package transactionscript;

import java.time.LocalDateTime;

public class EncounterNewAlien
{
    private UnitOfWork uow;

    public void encounterNewAlien(
        int byExplorer,
        int onPlanet,
        CreateAlienRequest alienEncountered)
    {
        uow.begin();
        try
        {
            // verify request data is valid
            // verify explorer exists
            // verify planet exists
            // create new Alien
            // add to dao
            // create Encounter
            // add to dao
            uow.commit();
        }
        catch (Exception e)
        {
            uow.rollback();
            // handle exception, log, rethrow, whatever
        }
    }
}

record CreateAlienRequest(
    int planetId,
    int explorerId,
    String alienSpecies,
    String[] alienCharacteristics,
    LocalDateTime timeOfEncounter)
{}

class UnitOfWork
{
    void begin()
    {
    }

    void commit()
    {
    }

    void rollback()
    {
    }
}