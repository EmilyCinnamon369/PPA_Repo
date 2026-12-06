// PUPPYSERVICEIMPL.JAVA
// This file contains the actual internal logic that is used by the service file.
    // IF ERRORS OCCUR:
        // check if ints should be replaced with longs
        // this shouldn't require @Autowired, since a single constructor has its dependancies injected automatically.

package com.ppa.enterprise.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ppa.enterprise.model.Puppy;
import com.ppa.enterprise.repository.PuppyRepository;

@Service
public class PuppyServiceImpl implements PuppyService {

        private final PuppyRepository puppyRepository; // creates a puppy repository object

        public PuppyServiceImpl(PuppyRepository puppyRepository) { // A constructor injection from Spring to automatically format the repo
            this.puppyRepository = puppyRepository;
        }

        @Override
        public List<Puppy> getAllPuppies() { // returns all entries in the repo
            return puppyRepository.findAll();
        }

        @Override
        public void savePuppy(Puppy puppy) { // saves an entry to the repo
            puppyRepository.save(puppy);
        }

        @Override
        public Puppy getPuppyById(long id) { // returns the puppy whose ID was called - alternatively, returns an error message.
            return puppyRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid puppy id: " + id));
        }

        @Override
        public void deletePuppy(Long id) { // deletes a puppy entry
            puppyRepository.deleteById(id);// corrected primitive long
        }
}