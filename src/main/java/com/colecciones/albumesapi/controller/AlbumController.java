package com.colecciones.albumesapi.controller;

import com.colecciones.albumesapi.Album;
import com.colecciones.albumesapi.service.AlbumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/albums")
public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    // Crear álbum
    @PostMapping
    public ResponseEntity<Album> crearAlbum(@RequestBody Album album) {
        Album nuevoAlbum = albumService.crearAlbum(album);
        return ResponseEntity.ok(nuevoAlbum);
    }

    // Listar álbumes
    @GetMapping
    public ResponseEntity<List<Album>> listarAlbumes() {
        List<Album> albums = albumService.listarAlbumes();
        return ResponseEntity.ok(albums);
    }

    // Actualizar álbum
    @PutMapping("/{id}")
    public ResponseEntity<Album> actualizarAlbum(@PathVariable Long id, @RequestBody Album album) {
        Album actualizado = albumService.actualizarAlbum(id, album);
        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar álbum
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAlbum(@PathVariable Long id) {
        boolean eliminado = albumService.eliminarAlbum(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
