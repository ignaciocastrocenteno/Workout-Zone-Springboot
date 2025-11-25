package com.workout_zone_springboot.model;

// Jakarta Persistence Library is from where JPA is going to use different modules to manage the Hibernate implementation
import jakarta.persistence.*;
import lombok.*;

// Jakarta Persistence Annotations
    /*
        - @Entity : It's used to denote a Java class that represents a domain/entity class within the project.
        - @Table(name = "EXACT_TABLE_NAME_OF_THE_SCHEMA") : If the SQL table name on the database differs to the exact
                                                            name of the entity/domain class, we can let to know Spring
                                                            about the actual name of the table's name and how our
                                                            entities should be referred as.
     */

// Lombok Annotations to define domain/entity related classes
/*
    Lombok Annotations for the class itself:
        - @NoArgsConstructor : Generates an empty, non-parametrized constructor (usually implemented just to fulfill
                                the 'Java Bean' requirements concept)
        - @AllArgsConstructor : Generates a parametrized constructor containing all the attributes that had been defined
                                in the class.
        - @Getter : Defines all the necessary getter methods for each specific attribute. All getters are public
        - @Setter : Defined all the necessary setter methods for each specific attribute. All setters are public, as well.
        - @Data : Defines all the accessing methods in a single annotation, both public getters & setters
        - @ToString : Redefines the toString() method default implementation for the current Java class, auto-implemented
                      in the most performant way possible.
        - @EqualsAndHashCode : Redefines the equals() and hashCode() method default implementations for the current Java
                               class, to keep: an object's identity, for each piece of data within a data structure;
                               faster binary search, by comparing the different hash codes; and a quick comparison method.

    Lombok Annotations, specifically for the attributes (they work with each other):
        - @Id : Defines an attribute that's going to work as the unique identifier, for each Entity instance that could
                be created.
        - @GeneratedValue(strategy = GenerationType.IDENTITY) : Defines the strategy on how the ID-related attribute is
                                                                going to work and what we should be expecting.
        - @Column(name = EXACT_COLUMN_NAME_ON_THE_TABLE) : As it could also happen with difference between the SQL table
                                                           name to be different from the entity/domain class name in
                                                           Java, we can also explicitly define the name of one or more
                                                           columns on a given SQL table to avoid errors in runtime.
                                                           We can specify the name of each column and map them into
                                                           the different attributes we have.
                                                           Spring Framework automatically converts the camelCase
                                                           syntax of the attributes to meet the snake_case syntax.
                                                           For example: if the attribute is called 'firstName' it's
                                                           going to be parsed as 'first_name' while working with the
                                                           entities within the Spring application, even more if the
                                                           app needs to map those values on the DB; it'll follow this
                                                           rule.
 */

@Entity
@Table(name = "customers")  // Exact name of the schema on the DB
@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@EqualsAndHashCode
public class Customer {
    /*
        Difference 1) -> To denote an 'ID' attribute, we have to use the Lombok annotation called @Id
        and also the define the behavior type that the property is going to have, which is expected to be
        a unique identifier. Because of that, we establish the attribute generation to be 'IDENTITY',
        meaning it won't repeat onto the DB, helping to achieve the uniqueness requirement.

        It's important to remark that the 'GenerationType.AUTO' can also be used. However, as it's not a
        standard way to define a unique identifier, some DB engines may have some issues while trying to
        map the corresponding attribute to a DB table column. That's why it's usually suggested to user
        'GenerationType.AUTO'.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     /*
         Difference 2) -> While using JPA and Hibernate for the DB persistence, we have to set all the attributes as
         objects. Those attributes which has primitive data types have to implement their Wrapper versions. This
         is formal technical requirement to use the Jakarta Persistence Library.

         Be aware of potential 'null' values since we're managing objects not primitives.
     */
    private Integer id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Enumerated(EnumType.STRING)    // To save the enum type value as a String within the database
    @Column(name = "membership_type")
    private MEMBERSHIP_TYPE membershipType;
}
