// PUPPYSERVICE.JAVA
// PuppyService.java contains core logic for saving, loading, and deleting puppy objects.
    // IF ERRORS OCCUR:
        // check if ints should be replaced with longs

package com.ppa.enterprise.service;

import java.util.List;

import com.ppa.enterprise.model.Puppy;

public interface PuppyService {

    List<Puppy> getAllPuppies(); // creates a list of puppy objects that contains all puppies

    void savePuppy(Puppy puppy); // adds a puppy object to the earlier created Puppy list

    Puppy getPuppyById(long id); // returns a puppy from the list that matches the input ID

    void deletePuppy(Long id); // deletes the ID's associated puppy from the list
    // corrected the version of long to a non-primitive
}