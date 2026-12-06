// PUPPYSERVICE.JAVA
// PuppyService.java contains core logic for saving, loading, and deleting puppy objects.
    // IF ERRORS OCCUR:
        // check if ints should be replaced with longs

package com.ppa.enterprise.service;

import com.ppa.enterprise.model.Puppy;
import java.util.List;

public interface PuppyService {

    List<Puppy> getAllPuppies(); // creates a list of puppy objects that contains all puppies

    void savePuppy(Puppy puppy); // adds a puppy object to the earlier created Puppy list

    Puppy getPuppyById(int id); // returns a puppy from the list that matches the input ID

    void deletePuppy(int id); // deletes the ID's associated puppy from the list
}