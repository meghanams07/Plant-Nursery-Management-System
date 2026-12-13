package com.springDataJPA.plant.plantService.impl;

import com.springDataJPA.plant.plantDao.PlantDao;
import com.springDataJPA.plant.plantDto.PlantDto;
import com.springDataJPA.plant.plantEntity.PlantEntity;
import com.springDataJPA.plant.plantService.PlantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlantServiceImpl implements PlantService {

    @Autowired
    PlantDao plantDao;

    @Override
    public boolean savePlant(PlantDto plantDto) {
        PlantEntity e = new PlantEntity();
        plantDto.setId(e.getId());
        plantDto.setName(e.getName());
        plantDto.setType(e.getType());
        plantDto.setPrice(e.getPrice());
        plantDto.setQuantity(e.getQuantity());
        plantDao.save(e);
        return true;
    }

    @Override
    public List<PlantDto> getAllPlants() {
        List<PlantDto> dtos = new ArrayList<>();
        List<PlantEntity> plantEntities = plantDao.findAll();
        for(PlantEntity e:plantEntities){
            PlantDto dto = new PlantDto();
            dto.setId(e.getId());
            dto.setName(e.getName());
            dto.setType(e.getType());
            dto.setPrice(e.getPrice());
            dto.setQuantity(e.getQuantity());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public boolean updatePlant(int id, PlantDto plantDto) {
        PlantEntity e = plantDao.findById(id).orElse(null);
        if(e != null){
            PlantEntity entity = new PlantEntity();
            plantDto.setId(entity.getId());
            plantDto.setName(entity.getName());
            plantDto.setType(entity.getType());
            plantDto.setPrice(entity.getPrice());
            plantDto.setQuantity(entity.getQuantity());
            plantDao.save(entity);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteById(int id) {
        plantDao.deleteById(id);
        return true;
    }

    @Override
    public List<PlantDto> getPlantByNameAndType(String name, String type) {
        List<PlantDto> dto = new ArrayList<>();
        List<PlantEntity> entities = plantDao.getPlantByNameAndType(name, type);
        for(PlantEntity e:entities){
            PlantDto d = new PlantDto();
            d.setId(e.getId());
            d.setName(e.getName());
            d.setType(e.getType());
            d.setPrice(e.getPrice());
            d.setQuantity(e.getQuantity());
            dto.add(d);
        }
        return dto;
    }
}
