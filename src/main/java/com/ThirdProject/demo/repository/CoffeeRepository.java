package com.ThirdProject.demo.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ThirdProject.demo.entity.Coffee;

public interface CoffeeRepository extends CrudRepository<Coffee, Long> {
    @Override
    List<Coffee> findAll();
}
