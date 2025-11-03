package com.fiorella.springcircuitbreaker.msvc_autos.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fiorella.springcircuitbreaker.msvc_autos.entity.Autos;
import com.fiorella.springcircuitbreaker.msvc_autos.entity.Vehicle;
import com.fiorella.springcircuitbreaker.msvc_autos.service.AutosService;

@RestController
@RequestMapping("/api/autos")
public class AutosController {
     private final Logger logger= LoggerFactory.getLogger(AutosController.class);

    @Autowired
    private CircuitBreakerFactory circuitBreakerFactory;

    @Autowired
    private AutosService autosService;

    @GetMapping
    public ResponseEntity<List<Autos>> list(@RequestHeader (name = "token-request",required =false)String tokenRequest,
    @RequestParam(name = "license", required = false) String license) {
        System.out.println("token-request"+tokenRequest);
        System.out.println("license"+license);
        return ResponseEntity.ok(autosService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Autos> detail(@PathVariable Long id) {
        Optional<Autos> optional = circuitBreakerFactory.create("autos").run(
            ()->{
                return autosService.findById(id);
            },
            (ex)->{
                logger.info("Error: "+ex.getMessage());
                Vehicle vehicle=new Vehicle(1L,"Ocurrio un problema","Espere","Porfavor","unos segundos",0,0);
                return Optional.of(new Autos(vehicle,5));

            }
        );
        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }



 
}
