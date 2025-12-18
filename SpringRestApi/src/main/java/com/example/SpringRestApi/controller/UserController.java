package com.example.SpringRestApi.controller;
//import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;


import com.example.SpringRestApi.DAO.UserDaoService;
import com.example.SpringRestApi.exception.UserNotFoundException;
import com.example.SpringRestApi.model.User;
import jakarta.validation.Valid;
//import org.springframework.hateoas.EntityModel;
//import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class UserController {


    private final UserDaoService userDaoService;

    public UserController(UserDaoService userDaoService){
        this.userDaoService=userDaoService;
    }

    @GetMapping("/users")
    public List<User> retrieveAllUsers(){
        return userDaoService.findAll();

    }

    //EntityModel
    //WebMvcLinkBuilder
//    @GetMapping("/users/{id}")
//    public EntityModel<User> retrieveUser1(@PathVariable int id){
//        User user=  userDaoService.findOne(id);
//
//        if(user== null)
//            throw new UserNotFoundException("id : " +id +"Not found ");
//
//        EntityModel<User> entityModel = EntityModel.of(user);
//
//        WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveAllUsers());
//        entityModel.add(link.withRel("all-users"));
//        return entityModel;
//    }

    //Post/Users
    @PostMapping("/users")
    public ResponseEntity<User> createUser( @Valid @RequestBody User user){
         User savedUser = userDaoService.save(user);

         //To return the location of the created user via URL like -  /users/{id}
        URI location= ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    //Delete- > //users/{id}
    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable int id){
        userDaoService.deleteById(id);

    }

}
