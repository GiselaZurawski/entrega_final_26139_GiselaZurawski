package com.talentotech.articulos.repositorio;

import com.talentotech.articulos.modelo.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticuloRepositorioInterfaz extends JpaRepository<Articulo, Long> {

    //findAll()
    //findById(Long id)
    //save(Articulo a)
    //deleteById(Long id)
    //count()
    //existById(Long id)

}
