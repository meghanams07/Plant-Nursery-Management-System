package com.springDataJPA.plant.plantController;

import com.springDataJPA.plant.plantDto.PlantDto;
import com.springDataJPA.plant.plantService.PlantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/plants")
@RestController
public class PlantController {
    @Autowired
    PlantService plantService;

    @PostMapping("/addPlant")
    public String savePlant(@RequestBody PlantDto plantDto) {
        boolean result = plantService.savePlant(plantDto);
        if(result){
            return "Plant saved Successfully";
        }else{
            return "Plant Not saved something went Wrong";
        }
    }

    @GetMapping("/getAllPlants")
    public List<PlantDto> getAllPlants(){
        List<PlantDto> plantDtos = plantService.getAllPlants();
        return plantDtos;
    }

    @PutMapping("/updatingPlant/{id}")
    public String updatePlant(@PathVariable("id")int id, @RequestBody PlantDto plantDto){
        boolean result = plantService.updatePlant(id, plantDto);
        if(result){
            return "plant updated successfully";
        }else{
            return "plant not updated successfully";
        }
    }

    @DeleteMapping("/deletePlant/{id}")
    public String deleteById(@PathVariable("id")int id){
         boolean delete = plantService.deleteById(id);
         if(delete){
             return "deleted Successfully";
         }else{
             return "Not deleted";
         }
    }

    @GetMapping("getPlantByNameAndType/{name}/{type}")
    public List<PlantDto> getPlantByNameAndType(@PathVariable("name")String name, @PathVariable("type")String type){
        List<PlantDto> dtos = plantService.getPlantByNameAndType(name, type);
        return dtos;
    }
}


