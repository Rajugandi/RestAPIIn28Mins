package com.example.SpringRestApi.controller;

import com.example.SpringRestApi.model.SomeBean;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class FilteringController {


    @GetMapping("/filtering")
    public SomeBean filtering(){

        SomeBean someBean = new SomeBean("value1", "value2", "value3");
        //MappingJacksonValue mappingJacksonValue = new MappingJacksonValue(someBean);
        return someBean;
    }

    @GetMapping("/filteringList")
    public List<SomeBean> filteringList(){
        return Arrays.asList(new SomeBean("value1", "value2", "value3"),
        new SomeBean("value4", "value5", "value6"));
    }
}
