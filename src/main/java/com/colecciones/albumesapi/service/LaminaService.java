package com.colecciones.albumesapi.service;

import com.colecciones.albumesapi.Lamina;
import com.colecciones.albumesapi.repository.LaminaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LaminaService {

    private final LaminaRepository laminaRepository;

    public LaminaService(LaminaRepository laminaRepository) {
        this.laminaRepository = laminaRepository;
    }

    // Crear lámina
    public Lamina crearLamina(Lamina lamina) {
        return laminaRepository.save(lamina);
    }

    // Obtener láminas de un álbum
    public List<Lamina> listarLaminasPorAlbum(Long albumId) {
        return laminaRepository.findByAlbumId(albumId);
    }

    // Actualizar lámina
    public Lamina actualizarLamina(Long id, Lamina laminaActualizada) {
        Optional<Lamina> optionalLamina = laminaRepository.findById(id);
        if (optionalLamina.isPresent()) {
            Lamina lamina = optionalLamina.get();
            lamina.setNombre(laminaActualizada.getNombre());
            lamina.setTipo(laminaActualizada.getTipo());
            lamina.setImagen(laminaActualizada.getImagen());
            lamina.setRepetida(laminaActualizada.isRepetida());
            return laminaRepository.save(lamina);
        } else {
            return null;
        }
    }

    // Eliminar lámina
    public boolean eliminarLamina(Long id) {
        if (laminaRepository.existsById(id)) {
            laminaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Listar láminas faltantes y repetidas de un álbum
    public List<Lamina> laminasRepetidas(Long albumId) {
        return laminaRepository.findByAlbumIdAndRepetidaTrue(albumId);
    }

    public List<Lamina> laminasFaltantes(Long albumId, List<Lamina> laminasCompletas) {
        // Devuelve las láminas que no están en el álbum
        List<Lamina> todasLaminas = laminaRepository.findByAlbumId(albumId);
        return laminasCompletas.stream()
                .filter(l -> !todasLaminas.contains(l))
                .collect(Collectors.toList());
    }
}
