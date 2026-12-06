// LOGINCONTROLLER.JAVA
// PuppyControl;er uses RequestMapping which isn't compatible with the login page's mapping.

package com.ppa.enterprise.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login") // mapping for login page
    public String showLoginPage() {
        return "login";
    }
}