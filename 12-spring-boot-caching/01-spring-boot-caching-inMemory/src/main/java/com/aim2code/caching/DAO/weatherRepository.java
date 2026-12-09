package com.aim2code.caching.DAO;

import com.aim2code.caching.entity.weather;
import org.springframework.data.jpa.repository.JpaRepository;

public interface weatherRepository extends JpaRepository<weather,Integer> {

    public weather findByCity(String city);

}
