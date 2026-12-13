package com.springDataJPA.plant.plantDao;

import com.springDataJPA.plant.plantEntity.PlantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PlantDao extends JpaRepository<PlantEntity,Integer> {
    @Query(value="select p from PlantEntity p where p.name =: name and p.type =: type")
    List<PlantEntity> getPlantByNameAndType(String name, String type);
}
