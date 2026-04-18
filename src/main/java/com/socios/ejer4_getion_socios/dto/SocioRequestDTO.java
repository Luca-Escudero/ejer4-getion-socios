package com.socios.ejer4_getion_socios.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

import com.socios.ejer4_getion_socios.validation.DniValido;
import com.socios.ejer4_getion_socios.validation.OnCreate;
import com.socios.ejer4_getion_socios.validation.OnUpdate;

@Data
public class SocioRequestDTO {

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(groups = OnCreate.class, message = "El DNI es obligatorio al crear un socio")
    @DniValido(groups = OnCreate.class) 
    private String dni;

    @NotBlank(groups = OnCreate.class, message = "El email es obligatorio")
    @Email(groups = {OnCreate.class, OnUpdate.class}, message = "Debe proporcionar un formato de email válido")
    private String email;

    @NotBlank(groups = OnCreate.class, message = "La contraseña es obligatoria al registrarse")
    @Size(min = 8, groups = OnCreate.class, message = "La contraseña debe tener al menos 8 caracteres")
    private String password;

    @NotNull(groups = OnCreate.class, message = "La fecha de nacimiento es obligatoria")
    @Past(groups = {OnCreate.class, OnUpdate.class}, message = "La fecha de nacimiento debe ser una fecha pasada")
    private LocalDate fechaNacimiento;

    @NotNull(groups = OnCreate.class, message = "Los datos de dirección son obligatorios")
    @Valid 
    private DireccionDTO direccion;
}