package com.socios.ejer4_getion_socios.repository;

import com.socios.ejer4_getion_socios.model.Socio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class SocioRepository {
    private List<Socio> socios = new ArrayList<>();

    public boolean existsByDni(String dni) {
        return socios.stream().anyMatch(s -> s.getDni().equals(dni));
    }

    public void save(Socio socio) {
        socios.add(socio);
    }

    public List<Socio> findAll() {
        return new ArrayList<>(socios);
    }
}

