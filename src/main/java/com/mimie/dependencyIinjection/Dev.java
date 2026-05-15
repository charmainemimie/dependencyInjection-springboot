package com.mimie.dependencyIinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class Dev {
    @Autowired // 1-field injection(a type of dependency injection
    //autowired automatically couples the Dev class to the laptop class for object creation
    //autowired looks for the type ie computer and Laptop is a type of computer.... this confuses when there are 2 objects (it looks for components with @Component
//use @Primary to choose the preferred bean
    //use can use a qualifier too-pass bean name, which is classname with small letter
    @Qualifier("desktop")
    private Computer comp;

    //2-constructor injection(a type of dependency injection)-you can remove @Autowired if you want
    /*public  Dev(Laptop laptop){
        this.laptop=laptop;
    }*/

    //3-setter injection(a type of dependency injection)-used with Autowired
    /*@Autowired
    public void setLaptop(Laptop laptop){
        this.laptop=laptop;
    }*/

    public void build(){
        comp.compile();
        System.out.println("charmy is building a spring app!");
    }
}
