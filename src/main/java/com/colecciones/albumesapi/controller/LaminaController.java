package com.colecciones.albumesapi.controller;

import com.colecciones.albumesapi.Lamina;
import com.colecciones.albumesapi.service.LaminaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/laminas")
public class LaminaController {

    private final LaminaService laminaService;

    public LaminaController(LaminaService laminaService) {
        this.laminaService = laminaService;
    }

    // Agregar lámina a un álbum
    @PostMapping
    public ResponseEntity<Lamina> crearLamina(@RequestBody Lamina lamina) {
        Lamina nuevaLamina = laminaService.crearLamina(lamina);
        return ResponseEntity.ok(nuevaLamina);
    }

    // Listar láminas de un álbum
    @GetMapping("/{albumId}")
    public ResponseEntity<List<Lamina>> listarLaminasPorAlbum(@PathVariable Long albumId) {
        List<Lamina> laminas = laminaService.listarLaminasPorAlbum(albumId);
        return ResponseEntity.ok(laminas);
    }

    // Listar láminas faltantes de un álbum
    @GetMapping("/faltantes/{albumId}")
    public ResponseEntity<List<Lamina>> laminasFaltantes(@PathVariable Long albumId) {

        List<Lamina> todasLaminas = laminaService.listarLaminasPorAlbum(albumId);
        List<Lamina> faltantes = laminaService.laminasFaltantes(albumId, todasLaminas);
        return ResponseEntity.ok(faltantes);
    }

    // Listar láminas repetidas de un álbum
    @GetMapping("/repetidas/{albumId}")
    public ResponseEntity<List<Lamina>> laminasRepetidas(@PathVariable Long albumId) {
        List<Lamina> repetidas = laminaService.laminasRepetidas(albumId);
        return ResponseEntity.ok(repetidas);
    }
}
