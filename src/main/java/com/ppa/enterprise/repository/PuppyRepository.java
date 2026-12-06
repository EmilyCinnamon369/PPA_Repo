// PUPPYREPOSITORY.JAVA
// This file uses JpaRepository to manage the puppy repository by automatically creating CRUD functions.
    // IF ERRORS OCCUR:
        // check if ints should be replaced with longs
        
package com.ppa.enterprise.repository;

import com.ppa.enterprise.model.Puppy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PuppyRepository extends JpaRepository<Puppy, Long> {
}