package com.Veterinaria.api.controller;

import com.Veterinaria.api.model.Mascota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private List<Mascota> mascotas = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<Mascota>> obtenerMascotas() {
        return ResponseEntity.ok(mascotas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerMascota(@PathVariable Long id) {
        for (Mascota m : mascotas) {
            if (m.getId().equals(id)) {
                return ResponseEntity.ok(m);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/menores")
    public ResponseEntity<List<Mascota>> mascotasMenores(@RequestParam int edad) {
        LocalDate limite = LocalDate.now().minusYears(edad);
        List<Mascota> resultado = new ArrayList<>();

        for (Mascota m : mascotas) {
            if (m.getFechaNacimiento().isAfter(limite)) {
                resultado.add(m);
            }
        }
        return ResponseEntity.ok(resultado);
    }

    @PostMapping
    public ResponseEntity<Mascota> crearMascota(@RequestBody Mascota mascota) {
        mascotas.add(mascota);
        return ResponseEntity.status(HttpStatus.CREATED).body(mascota);
    }
}
