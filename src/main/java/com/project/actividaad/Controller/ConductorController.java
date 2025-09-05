package com.project.actividaad.Controller;


import com.project.actividaad.Repo.ConductorRepository;
import com.project.actividaad.model.Conductor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/conductores")
public class ConductorController {

    private final ConductorRepository conductorRepo;

    public ConductorController(ConductorRepository conductorRepo){
        this.conductorRepo = conductorRepo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Conductor crear (@RequestBody Conductor c){

        return c;
    }

    @GetMapping
    public List<Conductor> listar(){
        return conductorRepo.findAll();
    }

    @PostMapping("/{id}")
    public Conductor obtener(@PathVariable Long id){
        return conductorRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Conductor no encontrado"));
    }
    @PutMapping("/{id}")
    public Conductor actualizar(@PathVariable Long id, @RequestBody Conductor datos) {
        Conductor c = conductorRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conductor no encontrado"));

        c.setNombre(datos.getNombre());
        c.setCorreo(datos.getCorreo());
        return conductorRepo.save(c);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        if (!conductorRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Conductor no encontrado");
        }
        conductorRepo.deleteById(id);
    }


}
