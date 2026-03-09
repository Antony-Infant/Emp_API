package com.Anton.EmployeeCURD;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class EmployeeController {

    public void aVoid(){
        System.out.println("I'm Invisible");
    }

    @GetMapping
    public String SayWelcome(){
        System.out.println("I'm Batman");
        return "Welcome";
    }

}
