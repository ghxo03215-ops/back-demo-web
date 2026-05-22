package com.ThirdProject.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ThirdProject.demo.dto.CoffeeDto;
import com.ThirdProject.demo.entity.Coffee;
import com.ThirdProject.demo.repository.CoffeeRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/coffee")
public class CoffeeApiController {
    
    private final CoffeeRepository coffeeRepository;

    // 전체 조회
    @GetMapping
    public List<Coffee> getCoffees(){
        return coffeeRepository.findAll();
    }

    // 하나만 조회
    @GetMapping("/{id}")
    public Coffee getCoffee(@PathVariable Long id){
        return coffeeRepository.findById(id).orElse(null);
    }

    // 커피 추가
    @PostMapping
    public Coffee createCoffee(@RequestBody CoffeeDto coffeeDto){
        Coffee coffee = coffeeDto.toEntity();
        Coffee saved = coffeeRepository.save(coffee);

        return saved;
    }

    // 커피 정보 수정

    // 커피 정보 삭제
}
