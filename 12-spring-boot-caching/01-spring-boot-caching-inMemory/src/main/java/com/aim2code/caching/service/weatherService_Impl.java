package com.aim2code.caching.service;

import com.aim2code.caching.DAO.weatherRepository;
import com.aim2code.caching.entity.weather;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class weatherService_Impl implements weatherService {

    private weatherRepository weatherRepository;

    @Autowired
    public weatherService_Impl(weatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    public List<weather> getAllCitysWeather() {
        waitForHalfSecond();
        List<weather> weathers = weatherRepository.findAll();
        return weathers;
    }

    public weather findbyCity(String city) {
        waitForHalfSecond();
        weather weather = weatherRepository.findByCity(city);
        return weather;
    }

    public weather findById(Integer id) {
        waitForHalfSecond();
        Optional<weather> weather =  weatherRepository.findById(id);
        if(weather.isPresent()){
            return weather.get();
        }
        return null;
    }

    public weather saveWeather(weather weatheru)
    {
        return weatherRepository.save(weatheru);
    }

    @Override
    public weather updateWeather(Integer id, weather weatheru) {

        Optional<weather> weath = weatherRepository.findById(id);
        if(weath.isPresent()){

            BeanUtils.copyProperties(weatheru, weath.get(), "id");

            return weatherRepository.save(weath.get());
        }
        else {
            System.out.println("Can't find weather by id " + id);
            return null;
        }
    }

    public String deleteById(Integer id) {
        weatherRepository.deleteById(id);
        return "weather deleted successfully";
    }

    public void waitForHalfSecond() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread was interrupted", e);
        }
    }

}
