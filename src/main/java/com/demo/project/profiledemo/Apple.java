package com.demo.project.profiledemo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class Apple {

    public Apple(){
        System.err.println("This is apple constructor");
    }

}
