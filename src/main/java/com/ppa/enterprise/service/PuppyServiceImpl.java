// PUPPYSERVICEIMPL.JAVA
// This file contains the actual internal logic that is used by the service file.

package com.ppa.enterprise.service;

import com.ppa.enterprise.model.Puppy;
import com.ppa.enterprise.repository.PuppyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PuppyServiceImpl implements PuppyService {

        private final PuppyRepository puppyRepository; //

        public PuppyServiceImpl(PuppyRepository puppyRepository) {
            this.puppyRepository = puppyRepository;
        }

        @Override
        public List<Puppy> getAllPuppies() {
            return puppyRepository.findAll();
        }

        @Override
        public void savePuppy(Puppy puppy) {
            puppyRepository.save(puppy);
        }

        @Override
        public Puppy getPuppyById(Long id) {
            return puppyRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid puppy id: " + id));
        }

        @Override
        public void deletePuppy(Long id) {
            puppyRepository.deleteById(id);
        }
}