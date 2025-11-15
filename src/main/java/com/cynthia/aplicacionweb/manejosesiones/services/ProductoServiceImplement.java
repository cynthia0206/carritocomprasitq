package com.cynthia.aplicacionweb.manejosesiones.services;

import com.cynthia.aplicacionweb.manejosesiones.models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService {
    @Override
    public List<Producto> listar () {
        return Arrays.asList(new Producto(1,"notebook","computacion", 175000),
                new Producto(2,"mesa escritorio","oficina",100000),
                new Producto(3,"teclado mecanico","computacion",40000));
    }

    @Override
    public Optional<Producto> PorId(int id) {

        /*Stream en Java es convertir una lista en una secuencia de elementos
         * sobe la cual se pueden aplicar operaciones funcionales como filter, map, collect
         * filter: aqui se filtra los elementos del stream
         * p-> representa cada Producto de la lista
         *p.getId().equals (id) compara el id del producto con id que recibimos como parámetro
         * Si el id coincide, el producto pasa el filtro; sino, se descarta.
         * findAny(): intenta encontrar un elemento cualquiera del Stream que cumpla la codición * si lo encuntra devuelbe un Optional <Producto>,
         * sino le encuentra devuelve Optional.empty()
         **/

        return listar().stream().filter(p->p.getIdProducto() == id).findAny();
    }

}