package com.sudhir.springdemo;

public class car extends Engine {
public void drive(){
    int start = super.start();
    if(start>=1){
        System.out.println("engine started....");
    }
}
}
