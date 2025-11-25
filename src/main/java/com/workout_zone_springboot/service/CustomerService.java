package com.workout_zone_springboot.service;

import com.workout_zone_springboot.model.Customer;
import com.workout_zone_springboot.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/*
    The Lombok Annotation @Service marks a class as service, which depends on a previously defined entity/domain class
    with its corresponding repository interface (the one that implements the JpaRepository interface).

    This annotation also denotes that this class is going to be part of the 'Spring's Object Factory' and it's going to
    be part of the application's lifecycle. Whether we don't define this class as @Service, the dependency injection
    won't be possible in any way, resulting in the impossibility to access the specific class instances and their methods,
    making the Spring application unusable.
 */
@Service
public class CustomerService implements ICustomerService<Customer> {
    /*
        @Autowired : A Dependency Injection from the 'Repository' layer to the 'Service' layer, generating a reference to
        the 'CustomerRepository' interface, related to this class. To achieve this purpose, we have to use the Lombok
        annotation @Autowired onto a private Object attribute. This dependency injection will allow us to interact with
        the corresponding repository which, at the same time, knows the related entity/domain Java class that's going
        to be handled to the DB engine.

        The dependency injection is a way to both keep a 'Correct Separation of Concerns' and also to protect the 'Data'
        layer and the DB itself, since we don't have direct access to it unless we interact with the 'Repository' layer.
        This type of architecture, keeps the Spring applications secure and well-defined.

        The dependency injection is automatically managed by Spring when using the annotation @Autowired.
     */
    @Autowired
    private ICustomerRepository customerRepository;

    // Implementation of all the transactional methods for the entity 'Customer' (non-core methods)
        @Override
        public List searchAll() {
            // The findAll() method is available thanks to the repository dependency injection, as well as the other methods
            List<Customer> customers = customerRepository.findAll();

            return customers;
        }

        @Override
        public Customer searchByID(Integer customerID) {
            /*
                Since this method returns a value that could be either the object we're looking for or 'null', we have
                to change the returning data type to Optional<NAME_OF_CLASS> whether we want to consider 2 different
                returning data types, or we can add a '.orElse(null)' statement at the end of the instruction, to keep
                only one returning data type.

                In this case, as we previously defined the returning value to be a single 'Customer' instance within the
                'ICustomerService' interface, to be consistent, we're going to keep the returning data type that way.
             */
            Customer customer = customerRepository.findById(customerID).orElse(null);

            return customer;
        }

        @Override
        public boolean saveRegister(Customer registerToUpdate) {
            /*
                If the customer's ID doesn't exist on the DB, then a creation is going to be performed. On the other
                hand, if the customer's ID does exist, an update will take place.
             */
            customerRepository.save(registerToUpdate);
            return true;
        }

        @Override
        public boolean deleteRegister(Customer registerToDelete) {
            /*
                The customer's ID is going to be taken by the framework and the register on the database related
                to that specific ID will be deleted. Otherwise, none operation will be performed since the ID doesn't
                exist.
             */
            customerRepository.delete(registerToDelete);
            return true;
        }

    // Implementation of all the other methods, which contain business logic (core methods)
    // ....
}
