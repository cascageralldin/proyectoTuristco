package com.turismo.controller;

import com.turismo.DTO.response.ToursResponse;
import com.turismo.Util.ModelMapperUtil;
import com.turismo.entity.Tours;
import com.turismo.service.IToursService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/tours")
@RequiredArgsConstructor
public class ToursController {

    private final IToursService service;

    @GetMapping("/page/{page}/size/{size}")
    public ResponseEntity<Page<ToursResponse>> page(
            @PathVariable Integer page,
            @PathVariable Integer size) {
        return ResponseEntity.ok(service.page(page, size));
    }

    @GetMapping
    public ResponseEntity<List<Tours>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToursResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                ModelMapperUtil.convertTo(service.findById(id), ToursResponse.class)
        );
    }

    @PostMapping
    public ResponseEntity<Tours> save(@RequestBody Tours tours) {
        return new ResponseEntity<>(service.save(tours), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tours> update(
            @PathVariable Integer id,
            @RequestBody Tours tours) {
        tours.setIdtours(id);
        return ResponseEntity.ok(service.update(tours));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
