package com.aim2code.caching.controller;

import com.aim2code.caching.entity.weather;
import com.aim2code.caching.service.cacheInspectionService;
import com.aim2code.caching.service.weatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class weatherController {

    private weatherService weatherService;
    private cacheInspectionService cacheInspectionService;

    @Autowired
    public weatherController(weatherService weatherService, cacheInspectionService cacheInspectionService) {
        this.weatherService = weatherService;
        this.cacheInspectionService = cacheInspectionService;
    }

    //find all avaialble weathers
    @GetMapping("/weather")
    @Cacheable(value = "weatherCache")
    public List<weather> getAllWeather(){
        return weatherService.getAllCitysWeather();
    }

    //find weather by city
    @GetMapping("/weather/{city}")
    @Cacheable(value = "weatherCache",key="#city")
    public weather findByCity(@PathVariable String city)
    {
        return weatherService.findbyCity(city);
    }

    //find weather by id
    @GetMapping("/weather/id/{id}")
    @Cacheable(value = "weatherCache",key = "#id")
    public weather findById(@PathVariable Integer id)
    {
        return weatherService.findById(id);
    }

    //add a city's weather
    @PostMapping("/weather")
    public weather saveWeather(@RequestBody weather weather)
    {
        return weatherService.saveWeather(weather);
    }

    //update a city by its ID
    @PutMapping("/weather/{id}")
    @CachePut(value = "weatherCache", key = "#id")
    public weather updateWeather(@PathVariable Integer id, @RequestBody weather weatheru)
    {
        return weatherService.updateWeather(id, weatheru);
    }

    //delete a city's weather by ID
    @DeleteMapping("/weather/{id}")
    @CacheEvict(value = "weatherCache", key = "#id")
    public String deleteById(@PathVariable Integer id)
    {
        return weatherService.deleteById(id);
    }

    //find the cache for debug
    @GetMapping("/weather/cache/{cacheName}")
    public void getCacheDetails(@PathVariable String cacheName){
        cacheInspectionService.printCacheContents(cacheName);
    }

}
