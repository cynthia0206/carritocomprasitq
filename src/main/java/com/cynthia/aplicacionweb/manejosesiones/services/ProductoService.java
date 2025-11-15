package com.cynthia.aplicacionweb.manejosesiones.services;

import com.cynthia.aplicacionweb.manejosesiones.models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> PorId(int id);
}
