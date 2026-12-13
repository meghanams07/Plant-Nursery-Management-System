package com.springDataJPA.plant.plantEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="PlantEntity")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PlantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="name")
    private String name;

    @Column(name="type")
    private String type;

    @Column(name="price")
    private int price;

    @Column(name="quantity")
    private int quantity;
}
