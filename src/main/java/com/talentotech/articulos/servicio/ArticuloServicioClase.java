package com.talentotech.articulos.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.talentotech.articulos.modelo.Articulo;
import com.talentotech.articulos.repositorio.ArticuloRepositorioInterfaz;

@Service
public class ArticuloServicioClase implements ArticuloServicioInterfaz {

    //inyeccion del repositorio que maneja los datos
    private final ArticuloRepositorioInterfaz articuloRepositorio;

    //contructor para inyectar las dependencias
    @Autowired
    public ArticuloServicioClase(ArticuloRepositorioInterfaz articuloRespositorio){
        this.articuloRepositorio = articuloRespositorio;
    }

    //sobre escritura de metodos
    @Override
    public List<Articulo>listaArticulos(){
        return articuloRepositorio.findAll();
    }

    @Override
    public Optional<Articulo> obtenerArticuloPorId(Long id){
         return articuloRepositorio.findById(id);
    }

    @Override
    public Articulo guardarArticulo(Articulo articulo){
        return articuloRepositorio.save(articulo);
    }

    @Override
    public Articulo actualizarArticulo(Long id, Articulo articulo){
        articulo.setId(id);
        return articuloRepositorio.save(articulo);
    }

    @Override
    public void eliminarArticulo(Long id){
        articuloRepositorio.deleteById(id);
    }

}
