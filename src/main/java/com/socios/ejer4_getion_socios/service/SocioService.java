package com.socios.ejer4_getion_socios.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.socios.ejer4_getion_socios.dto.SocioRequestDTO;
import com.socios.ejer4_getion_socios.dto.SocioResponseDTO;
import com.socios.ejer4_getion_socios.exception.DniDuplicadoException;
import com.socios.ejer4_getion_socios.exception.SocioNoEncontradoException;
import com.socios.ejer4_getion_socios.model.Socio;
import com.socios.ejer4_getion_socios.repository.SocioRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class SocioService {
    
    @Autowired
    private SocioRepository socioRepository;
    
    public void crearSocio(SocioRequestDTO dto) {
        
        if (socioRepository.existsByDni(dto.getDni())) {
            throw new DniDuplicadoException();
        }

        Socio nuevoSocio = new Socio();
        nuevoSocio.setId((long) (socioRepository.findAll().size() + 1)); 
        nuevoSocio.setNombre(dto.getNombre());
        nuevoSocio.setApellido(dto.getApellido());
        nuevoSocio.setDni(dto.getDni());
        nuevoSocio.setEmail(dto.getEmail());
        nuevoSocio.setPassword(dto.getPassword());
        nuevoSocio.setFechaNacimiento(dto.getFechaNacimiento());
        nuevoSocio.setFechaRegistro(LocalDateTime.now()); 
        nuevoSocio.setFechaVencimientoMembresia(LocalDate.now().plusYears(1));
        nuevoSocio.setDireccion(dto.getDireccion());


        socioRepository.save(nuevoSocio);
    }

    public void actualizarSocio(Long id, SocioRequestDTO dto) {
    
        Socio socioExistente = socioRepository.findAll().stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new SocioNoEncontradoException("No existe un socio con el ID: " + id));

    
        socioExistente.setNombre(dto.getNombre()); 
        socioExistente.setApellido(dto.getApellido()); 
        
        if (dto.getEmail() != null) socioExistente.setEmail(dto.getEmail());
        if (dto.getFechaNacimiento() != null) socioExistente.setFechaNacimiento(dto.getFechaNacimiento());

        if (dto.getDireccion() != null) {
            socioExistente.setDireccion(dto.getDireccion());
        }
    
    }

    public SocioResponseDTO obtenerSocioPorId(Long id) {
        Socio socio = socioRepository.findAll().stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new SocioNoEncontradoException("No existe un socio con el ID: " + id));

        SocioResponseDTO response = new SocioResponseDTO();
        response.setId(socio.getId());
        response.setNombre(socio.getNombre());
        response.setApellido(socio.getApellido());
        response.setEmail(socio.getEmail());
        response.setFechaRegistro(socio.getFechaRegistro());
        response.setDireccion(socio.getDireccion()); 
        
        response.setEstadoMembresia(calcularEstado(socio.getFechaVencimientoMembresia()));
        
        return response;
    }

    private String calcularEstado(LocalDate fechaVencimiento) {
        if (fechaVencimiento == null) return "SIN MEMBRESIA";
        if (fechaVencimiento.isAfter(LocalDate.now())) return "ACTIVO";
        return "VENCIDO"; 
    }
}