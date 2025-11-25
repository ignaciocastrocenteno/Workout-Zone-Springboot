package com.workout_zone_springboot.service;

import com.workout_zone_springboot.model.Customer;

import java.util.List;

/**
 * This interface ICustomerService was created to simplify and generalize the behavior of all the DAO (Data Access Object)
 * classes to be implemented in this project. The main idea is to reuse the written code, by applying the DRY and KISS
 * principles.
 * @param <E>
 */
public interface ICustomerService<E> {
    // CRUD (Create-Read-Update-Delete) Interface
    /**
     * Recovers all the available registers from a given SQL table on the database.
     * @return A List object, filled with the all the entity/domain objects recovered.
     */
    List<E> searchAll();

    /**
     * Recovers a specific register from the database using its ID.
     * @param customerID
     * @return The customer register if it was already created before on the database. Otherwise, the return value
     * is going to be null.
     */
    Customer searchByID(Integer customerID);


    /*
         Since we're using Spring Framework for this project and JPA/Hibernate implementation to persist the information,
         we're going to have one single method for both creation and update of registers on the DB. If the object ID
         attribute is equal to 'null', then the register is going to be created on the DB with the specific data.
         However, if the object's ID does exist on the DB, then Spring is going to automatically update the register's
         information in full.

         This framework's behavior works autonomously.
     */
    boolean saveRegister(E registerToUpdate);


    /**
     * Deletes a register from the database, based on the register's ID obtained through the object received
     * as a parameter.
     * @param registerToDelete
     * @return True or false, whether the register was effectively removed from the database or not.
     */
    boolean deleteRegister(E registerToDelete);

    /*
        CONCLUSION: In some of this abstract methods, it would be enough to have the ID to search or delete a register
        from the database, but as a good practice, it's good idea to always have passed in the full object, so that
        we can use whatever information we might need for each casuistic.
     */
}
