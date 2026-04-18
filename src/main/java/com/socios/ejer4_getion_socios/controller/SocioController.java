package com.socios.ejer4_getion_socios.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.socios.ejer4_getion_socios.dto.SocioRequestDTO;
import com.socios.ejer4_getion_socios.dto.SocioResponseDTO;
import com.socios.ejer4_getion_socios.service.SocioService;
import com.socios.ejer4_getion_socios.validation.OnCreate;
import com.socios.ejer4_getion_socios.validation.OnUpdate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api")
public class SocioController {
    @Autowired
    private SocioService socioService; 

    @PostMapping("/socios")
    public ResponseEntity<?> crearSocio(@Validated(OnCreate.class) @RequestBody SocioRequestDTO dto) {
        socioService.crearSocio(dto); 
        return ResponseEntity.ok("Socio creado correctamente");
    }

    @PutMapping("/socios/{id}")
    public ResponseEntity<?> actualizarSocio(
            @Validated(OnUpdate.class) @RequestBody SocioRequestDTO dto,
            @PathVariable Long id) {
        
        socioService.actualizarSocio(id, dto); 
        
        return ResponseEntity.ok("Socio actualizado correctamente");
    }
    

    @GetMapping("/socios/{id}")
public ResponseEntity<SocioResponseDTO> obtenerSocio(@PathVariable Long id) {
    return ResponseEntity.ok(socioService.obtenerSocioPorId(id));
}
    

}
