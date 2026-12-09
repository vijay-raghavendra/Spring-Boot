package com.aim2code.caching.service;

import com.aim2code.caching.entity.weather;

import java.util.List;

public interface weatherService {

    public List<weather> getAllCitysWeather();

    public weather findbyCity(String city);

    public weather findById(Integer id);

    public weather saveWeather(weather weatheru);

    public weather updateWeather(Integer id,weather weatheru);

    public String deleteById(Integer id);
}
