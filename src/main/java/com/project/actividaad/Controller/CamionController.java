package com.project.actividaad.Controller;

import com.project.actividaad.Repo.CamionRepository;
import com.project.actividaad.Repo.ConductorRepository;
import com.project.actividaad.model.Camion;
import com.project.actividaad.model.Conductor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
    @RestController
    @RequestMapping("/api/camiones")
    public class CamionController {

        private final CamionRepository camionRepo;
        private final ConductorRepository conductorRepo;

        public CamionController(CamionRepository camionRepo, ConductorRepository conductorRepo) {
            this.camionRepo = camionRepo;
            this.conductorRepo = conductorRepo;
        }

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public Camion crear(@RequestBody CamionRequest req) {
            Conductor conductor = conductorRepo.findById(req.conductorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Conductor no existe"));

            return null;
        }

        @GetMapping
        public List<Camion> listar() {
            return camionRepo.findAll();
        }

        @GetMapping("/{id}")
        public Camion obtener(@PathVariable Long id) {
            return camionRepo.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Camión no encontrado"));
        }

        @PutMapping("/{id}")
        public Camion actualizar(@PathVariable Long id,  @RequestBody CamionRequest req) {
            Camion camion = camionRepo.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Camión no encontrado"));



            Conductor conductor = conductorRepo.findById(req.conductorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Conductor no existe"));


            camion.setConductor(conductor);
            return camionRepo.save(camion);
        }

        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void eliminar(@PathVariable Long id) {
            if (!camionRepo.existsById(id)) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Camión no encontrado");
            }
            camionRepo.deleteById(id);
        }
}
