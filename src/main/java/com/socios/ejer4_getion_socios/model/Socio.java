package com.socios.ejer4_getion_socios.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.socios.ejer4_getion_socios.dto.DireccionDTO;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Socio {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private String password;
    private LocalDate fechaNacimiento;
    private LocalDateTime fechaRegistro;
    public LocalDate FechaVencimientoMembresia;
    private DireccionDTO direccion;

   
}