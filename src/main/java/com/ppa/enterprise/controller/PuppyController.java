// PUPPYCONTROLLER.JAVA
// this is the intemediate between the view and the models.
    // IF ERRORS OCCUR:
        // check if ints should be replaced with longs
        
package com.ppa.enterprise.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ppa.enterprise.model.Puppy;
import com.ppa.enterprise.service.PuppyService;

@Controller
@RequestMapping("/puppies")
public class PuppyController {

    private final PuppyService puppyService;

    public PuppyController(PuppyService puppyService) {
        this.puppyService = puppyService;
    }

    @GetMapping("/list") // read entry
    public String listPuppies(Model theModel) {
        theModel.addAttribute("puppies", puppyService.getAllPuppies());
        return "list-puppies";
    }

    @GetMapping("/showNewPuppyForm") // create entry
    public String showNewPuppyForm(Model theModel) {
        theModel.addAttribute("puppy", new Puppy());
        return "puppy-form";
    }

    @PostMapping("/savePuppy") // save entry
    public String savePuppy(@ModelAttribute("puppy") Puppy puppy) {
        puppyService.savePuppy(puppy);
        return "redirect:/puppies/list";
    }

    @GetMapping("/showFormForUpdate") // update entry
    public String showFormForUpdate(@RequestParam("puppyId") long theId, Model theModel) {
        theModel.addAttribute("puppy", puppyService.getPuppyById(theId));
        return "puppy-form";
    }

    @PostMapping("/delete") // delete entry
    public String deletePuppy(@RequestParam("puppyId") Long theId) {// corrected the primitive long
        puppyService.deletePuppy(theId);
        return "redirect:/puppies/list";
    }
}
