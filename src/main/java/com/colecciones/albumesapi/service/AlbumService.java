package com.colecciones.albumesapi.service;

import com.colecciones.albumesapi.Album;
import com.colecciones.albumesapi.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;

    // Constructor para inyectar el repositorio
    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    // Crear álbum
    public Album crearAlbum(Album album) {
        return albumRepository.save(album);
    }

    // Obtener lista de álbumes
    public List<Album> listarAlbumes() {
        return albumRepository.findAll();
    }

    // Actualizar álbum
    public Album actualizarAlbum(Long id, Album albumActualizado) {
        Optional<Album> optionalAlbum = albumRepository.findById(id);
        if (optionalAlbum.isPresent()) {
            Album album = optionalAlbum.get();
            album.setNombre(albumActualizado.getNombre());
            album.setFechaLanzamiento(albumActualizado.getFechaLanzamiento());
            return albumRepository.save(album);
        } else {
            return null;
        }
    }

    // Eliminar álbum
    public boolean eliminarAlbum(Long id) {
        if (albumRepository.existsById(id)) {
            albumRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
