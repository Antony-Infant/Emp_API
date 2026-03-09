package com.Anton.AutoMobile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    //Field Injection
    //@Autowired
    private Engine engine;

    @Autowired
    public Car(Engine engine){
        this.engine = engine;
    }

    public void sira(){
        engine.type();
    }
}
