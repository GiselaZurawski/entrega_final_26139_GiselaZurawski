package com.talentotech.articulos.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.talentotech.articulos.servicio.ArticuloServicioInterfaz;
import com.talentotech.articulos.modelo.Articulo;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController //maneja las peticiones HTTP
@RequestMapping("/api/articulos") //define la ruta para todas las peticiones

public class ArticuloControlador {

    //inyeccion del servicio
    private final ArticuloServicioInterfaz articuloServicio;

    //constructor
    @Autowired
    public ArticuloControlador(ArticuloServicioInterfaz articuloServicio){
        this.articuloServicio = articuloServicio;
    }

    @GetMapping
    public List<Articulo>listar(){
        return articuloServicio.listaArticulos();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Articulo>obtenerPorId(@PathVariable Long id){
        return articuloServicio.obtenerArticuloPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Articulo crear(@RequestBody Articulo articulo){
        return articuloServicio.guardarArticulo(articulo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Articulo>actualizar(@PathVariable Long id, @RequestBody Articulo articulo){
        if(articuloServicio.obtenerArticuloPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(articuloServicio.actualizarArticulo(id, articulo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>eliminar(@PathVariable Long id){
        if(articuloServicio.obtenerArticuloPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        articuloServicio.eliminarArticulo(id);
        return ResponseEntity.noContent().build();
    }


}
