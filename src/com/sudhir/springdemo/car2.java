package com.sudhir.springdemo;

public class car2 {
    void drive(){
        Engine engine = new Engine();
        int start = engine.start();
        if(start>=1){
            System.out.println("engine started........");
        }
    }
}
