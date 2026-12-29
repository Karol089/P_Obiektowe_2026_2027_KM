package zad20;

import java.util.List;

public interface Repository<ID, T> {
    void save(T value);

    T findById(ID id);

    List<T> findAll();
}
