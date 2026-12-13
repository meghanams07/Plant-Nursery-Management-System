package com.springDataJPA.plant.plantDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlantDto {
    private Integer id;
    private String name;
    private String type;
    private int price;
    private int quantity;
}
