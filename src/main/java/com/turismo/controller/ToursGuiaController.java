package com.turismo.controller;

import com.turismo.entity.ToursGuia;
import com.turismo.service.IToursGuiaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/toursguia")
@RequiredArgsConstructor
public class ToursGuiaController {

    private final IToursGuiaService service;

    @GetMapping
    public ResponseEntity<List<ToursGuia>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToursGuia> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ToursGuia> save(@RequestBody ToursGuia toursGuia) {
        return new ResponseEntity<>(service.save(toursGuia), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ToursGuia> update(
            @PathVariable Integer id,
            @RequestBody ToursGuia toursGuia) {
        toursGuia.setId(id);
        return ResponseEntity.ok(service.update(toursGuia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}