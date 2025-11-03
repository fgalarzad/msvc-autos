package com.fiorella.springcircuitbreaker.msvc_autos.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fiorella.springcircuitbreaker.msvc_autos.entity.Autos;
import com.fiorella.springcircuitbreaker.msvc_autos.entity.Vehicle;
import com.fiorella.springcircuitbreaker.msvc_autos.service.AutosService;

@Service
public class AutosServiceImpl implements AutosService{

    @Autowired
    private WebClient.Builder webClient;

    @Override
    public List<Autos> findAll() {
        return webClient.build()
            .get()
            .uri("/api/vehicles")
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToFlux(Vehicle.class)
            .map(vehicle -> new Autos(vehicle, new Random().nextInt(10)))
            .collectList()
            .block();
    }

    @Override
    public Optional<Autos> findById(Long id) {
        Map<String, Long> params = new HashMap<>();
        params.put("id", id);
        return Optional.ofNullable(webClient.build()
            .get()
            .uri("/api/vehicles/{id}", params)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToMono(Vehicle.class)
            .map(vehicle -> new Autos(vehicle, new Random().nextInt(10)))
            .block()
        );
    }
}
