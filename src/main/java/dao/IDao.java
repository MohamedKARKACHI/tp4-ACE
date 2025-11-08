package dao;

import java.util.List;

/**
 * Generic Data Access Object interface
 * Provides CRUD operations for entity management
 * 
 * @param <T> The entity type
 */
public interface IDao<T> {
    
    /**
     * Creates a new entity in the database
     * @param entity The entity to create
     * @return true if creation successful, false otherwise
     */
    boolean create(T entity);
    
    /**
     * Deletes an entity from the database
     * @param entity The entity to delete
     * @return true if deletion successful, false otherwise
     */
    boolean delete(T entity);
    
    /**
     * Updates an existing entity in the database
     * @param entity The entity to update
     * @return true if update successful, false otherwise
     */
    boolean update(T entity);
    
    /**
     * Finds an entity by its ID
     * @param id The entity ID
     * @return The entity if found, null otherwise
     */
    T findById(int id);
    
    /**
     * Retrieves all entities from the database
     * @return List of all entities
     */
    List<T> findAll();
}
