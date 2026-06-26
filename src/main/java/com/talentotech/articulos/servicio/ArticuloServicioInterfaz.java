package com.talentotech.articulos.servicio;

import com.talentotech.articulos.modelo.Articulo;
import java.util.List;
import java.util.Optional;

public interface ArticuloServicioInterfaz {

    List<Articulo>listaArticulos();
    Optional<Articulo>obtenerArticuloPorId(Long id);
    Articulo guardarArticulo(Articulo articulo);
    Articulo actualizarArticulo(Long id, Articulo articulo);
    void eliminarArticulo(Long id);
    
}
