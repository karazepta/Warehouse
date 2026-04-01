package domain.repository;

import java.util.List;

public interface CRUDRepository<T> {
    void create(T item);

    void deleteById(Long id);

    List<T> getAll();

    T getById(Long id);
}
