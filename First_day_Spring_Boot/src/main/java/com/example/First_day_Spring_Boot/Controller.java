package com.example.First_day_Spring_Boot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Controller {
@GetMapping("name")
public String name(){
    return  "my name is Turki Alharbi";
}

@GetMapping("/age")
public String age (){
    return  "My age is 23";
}

@GetMapping("/check/status")
public  String state(){
return "Everything is OK";
    }

@GetMapping("/health")
    public  String health (){
    return "Server health is up and running";
    }


    @GetMapping("/names")
    public ArrayList<String> arry(){
    ArrayList <String> name= new ArrayList<>();
    name.add("turki");
    name.add("ahmed");
    name.add("osama");
    return  name;
    }



}
