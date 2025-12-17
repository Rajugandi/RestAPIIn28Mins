package com.example.SpringRestApi.controller;


import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
public class NewController {

    private MessageSource messageSource;
    public NewController(MessageSource messageSource){
        this.messageSource= messageSource;
    }
    @GetMapping(path = "/hello")
    public String helloWorld(){
        return "Hey new project!";
    }

    @GetMapping(path = "/helloBean")
    public HelloWorldBean helloWorldBean(){
        return new HelloWorldBean( "Hey new project with new Bean created!  we have created this bean and returned the bean");
    }


    //path paramters
    //Users/{id}2
    @GetMapping(path = "/hello/path/{name}" )
    public HelloWorldBean helloWorldPathvariable(@PathVariable String name){

        return new HelloWorldBean(String.format("hello new Project , %s", name));

    }

    @GetMapping(path = "/hello-internalized")
    public String helloWorldInternationalized(){
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("good.morning.message",null ,"default message" ,locale);
        //return "Hey new project! V2";
    }
}
