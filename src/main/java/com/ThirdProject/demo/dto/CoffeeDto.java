package com.ThirdProject.demo.dto;

import com.ThirdProject.demo.entity.Coffee;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CoffeeDto {
    private String name;
    private Integer price;

    public Coffee toEntity(){
        return new Coffee(name, price);
    }
}
