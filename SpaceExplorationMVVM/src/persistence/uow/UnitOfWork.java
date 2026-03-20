package persistence.uow;

public interface UnitOfWork {
    void commit();

    void rollback();
}
