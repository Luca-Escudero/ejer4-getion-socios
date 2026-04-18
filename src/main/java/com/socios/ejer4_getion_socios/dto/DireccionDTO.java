package com.socios.ejer4_getion_socios.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.socios.ejer4_getion_socios.validation.OnCreate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DireccionDTO {
    
    @NotBlank(groups = OnCreate.class, message = "calle obligatoria")
    @Size(min = 5, max = 150, message = "calle debe tener entre 5 y 150 caracteres", groups = OnCreate.class)
    private String calle;

    @NotBlank(groups = OnCreate.class, message = "cuidad obligatoria")
    @Size(min = 3, max = 80, message = "Cuidad debe tener entre 3 y 80 caracteres", groups = OnCreate.class)
    private String ciudad;

    @NotBlank(groups = OnCreate.class, message = "Provincia obligatoria")
    private String provincia;

    @Pattern(regexp="\\d{4}", message = "Codigo postal debe ser de 4 digitos", groups = OnCreate.class)
    private String codigoPostal;
}