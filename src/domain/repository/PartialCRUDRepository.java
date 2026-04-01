package domain.repository;

import java.util.ArrayList;

public interface PartialCRUDRepository<T> {
    void add(T item);

    void deleteById(Long id);

    ArrayList<T> getAll();

    T getById(Long id);
}
