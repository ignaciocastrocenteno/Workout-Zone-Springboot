package com.workout_zone_springboot.repository;

import com.workout_zone_springboot.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

/*
    For each Repository interface we have, related to class model, we need to extend each interface using another
    interface proposed by the Spring Framework called JpaRepository<>, passing in the domain/entity class we'll be working
    with (as the first param) and the data type that's linked to class' ID attribute (as second param)

    For example, here we're creating the 'CustomerRepository', in other words the interface that defines the abstract
    non-core methods of the class 'Customer.java' we've already defined, describing the necessary CRUD methods to
    manage the entity on the DB.

    Finally, although we're defining a new interface that's going to work as the repository for a given class and,
    theoretically speaking, we shouldn't be able to create objects based on an interface, the Spring Framework is
    going to use each interface to make its 'Object Factory' work and to generate each object type for the project. In
    other words, Spring is going to create objects indirectly using the user-defined interfaces that extend from
    JpaRepository.
 */
public interface ICustomerRepository extends JpaRepository<Customer, Integer> {
}
