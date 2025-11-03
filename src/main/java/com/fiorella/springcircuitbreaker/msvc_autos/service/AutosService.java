package com.fiorella.springcircuitbreaker.msvc_autos.service;

import java.util.List;
import java.util.Optional;

import com.fiorella.springcircuitbreaker.msvc_autos.entity.Autos;

public interface AutosService {
    
    List<Autos> findAll();

    Optional<Autos> findById(Long id);

}
