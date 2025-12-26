package com.colecciones.albumesapi.repository;

import com.colecciones.albumesapi.Lamina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LaminaRepository extends JpaRepository<Lamina, Long> {

    // Método para obtener todas las láminas de un álbum
    List<Lamina> findByAlbumId(Long albumId);

    // Método para obtener láminas repetidas de un álbum
    List<Lamina> findByAlbumIdAndRepetidaTrue(Long albumId);
}
