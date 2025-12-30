public interface CrudService<T> {
    void create(T data);
    void read();
    void update(T data);
    void delete(int id);
}
