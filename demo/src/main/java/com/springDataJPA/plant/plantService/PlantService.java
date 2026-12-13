package com.springDataJPA.plant.plantService;

import com.springDataJPA.plant.plantDto.PlantDto;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface PlantService {
    boolean savePlant(PlantDto plantDto);

    List<PlantDto> getAllPlants();

    boolean updatePlant(int id, PlantDto plantDto);

    boolean deleteById(int id);

    List<PlantDto> getPlantByNameAndType(String name, String type);
}
