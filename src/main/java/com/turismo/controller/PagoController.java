package com.turismo.controller;

import com.turismo.entity.Pago;
import com.turismo.service.IPagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final IPagoService service;

    @GetMapping
    public ResponseEntity<List<Pago>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Pago> save(@RequestBody Pago pago) {
        return new ResponseEntity<>(service.save(pago), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pago> update(
            @PathVariable Integer id,
            @RequestBody Pago pago) {
        pago.setIdpago(id);
        return ResponseEntity.ok(service.update(pago));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}