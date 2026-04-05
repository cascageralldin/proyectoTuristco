package com.turismo.controller;

import com.turismo.DTO.response.GuiaResponse;
import com.turismo.Util.ModelMapperUtil;
import com.turismo.entity.Guia;
import com.turismo.service.IGuiaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/guias")
@RequiredArgsConstructor
public class GuiaController {

    private final IGuiaService service;

    @GetMapping("/page/{page}/size/{size}")
    public ResponseEntity<Page<GuiaResponse>> page(
            @PathVariable Integer page,
            @PathVariable Integer size) {
        return ResponseEntity.ok(service.page(page, size));
    }

    @GetMapping
    public ResponseEntity<List<Guia>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuiaResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                ModelMapperUtil.convertTo(service.findById(id), GuiaResponse.class)
        );
    }

    @PostMapping
    public ResponseEntity<Guia> save(@RequestBody Guia guia) {
        return new ResponseEntity<>(service.save(guia), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Guia> update(
            @PathVariable Integer id,
            @RequestBody Guia guia) {
        guia.setIdguia(id);
        return ResponseEntity.ok(service.update(guia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
