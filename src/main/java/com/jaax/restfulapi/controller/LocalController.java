package com.jaax.restfulapi.controller;

import com.jaax.restfulapi.entity.Local;
import com.jaax.restfulapi.error.LocalNotFoundException;
import com.jaax.restfulapi.service.LocalService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j; // <-- Se agrega la importación para los Logs
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Slf4j // <-- Esta anotación activa automáticamente el objeto "log"
public class LocalController {

    @Autowired
    LocalService localService;

    @GetMapping("/findLocalById/{id}")
    Local findLocalById(@PathVariable Long id) throws LocalNotFoundException {
        log.info("Petición GET recibida. Buscando local con ID: {}", id);
        return localService.findLocalById(id);
    }

    @GetMapping("/findLocalByNameWithJPQL/{name}")
    Optional<Local> findLocalByNameWithJPQL(@PathVariable String name){
        log.info("Petición GET (JPQL) recibida. Buscando local por nombre: {}", name);
        return localService.findLocalByNameWithJPQL(name);
    }

    @GetMapping("/findByName/{name}")
    Optional<Local> findByName (@PathVariable String name) {
        log.info("Petición GET recibida. Buscando por nombre exacto: {}", name);
        return localService.findByName(name);
    }

    @GetMapping("/findByNameIgnoreCase/{name}")
    Optional<Local> findByNameIgnoreCase(@PathVariable String name){
        log.info("Petición GET recibida. Buscando por nombre (Ignore Case): {}", name);
        return localService.findByNameIgnoreCase(name);
    }

    @GetMapping("/findAllLocals")
    public List<Local> findAllLocals(){
        log.info("Petición GET recibida. Solicitando la lista completa de locales.");
        return localService.findAllLocals();
    }

    @PostMapping("/saveLocal")
    public Local saveLocal(@Valid @RequestBody Local local){
        log.info("Petición POST recibida. Intentando guardar local - Nombre: {}, Código: {}", local.getName(), local.getCode());
        return localService.saveLocal(local);
    }

    @PutMapping("/updateLocal/{id}")
    public Local updateLocal(@PathVariable Long id, @RequestBody Local local){
        log.info("Petición PUT recibida. Intentando actualizar el local con ID: {}", id);
        return localService.updateLocal(id, local);
    }

    @DeleteMapping("/deleteLocal/{id}")
    public String deleteLocal(@PathVariable Long id) {
        log.warn("Petición DELETE recibida. Se va a eliminar el local con ID: {}", id);
        localService.deleteLocal(id);
        log.info("Local con ID: {} eliminado exitosamente.", id);
        return "Successfully deleted";
    }

}