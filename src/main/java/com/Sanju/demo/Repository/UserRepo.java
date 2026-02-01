package com.Sanju.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Sanju.demo.Model.Users;


@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {

    // Users findByName(String name);
    Users findByName(String name);
}
