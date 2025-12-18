package com.example.SpringRestApi.repository;

import com.example.SpringRestApi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRespository extends JpaRepository<User,Integer> {
}
