package com.mimie.dependencyIinjection;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {
    public void compile(){
        System.out.println("compiling on laptop");
    }
}
