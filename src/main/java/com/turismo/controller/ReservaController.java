package com.turismo.controller;

import com.turismo.DTO.request.ReservaRequest;
import com.turismo.DTO.response.ReservaResponse;
import com.turismo.Util.ModelMapperUtil;
import com.turismo.entity.Reserva;
import com.turismo.service.IReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final IReservaService service;

    @GetMapping
    public ResponseEntity<List<ReservaResponse>> findAll() {
        List<Reserva> reservas = service.findAll();
        List<ReservaResponse> responses = reservas.stream()
                .map(r -> ModelMapperUtil.convertTo(r, ReservaResponse.class))
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                ModelMapperUtil.convertTo(service.findById(id), ReservaResponse.class)
        );
    }

    // Igual que el profesor: /transactional para saveTransactional
    @PostMapping("/transactional")
    public ResponseEntity<ReservaResponse> saveTransactional(
            @Valid @RequestBody ReservaRequest request) {
        Reserva reserva = service.saveTransactional(
                ModelMapperUtil.convertTo(request, Reserva.class)
        );
        return new ResponseEntity<>(
                ModelMapperUtil.convertTo(reserva, ReservaResponse.class),
                HttpStatus.CREATED
        );
    }

    @PostMapping
    public ResponseEntity<ReservaResponse> save(
            @Valid @RequestBody ReservaRequest request) {
        Reserva reserva = service.save(
                ModelMapperUtil.convertTo(request, Reserva.class)
        );
        return new ResponseEntity<>(
                ModelMapperUtil.convertTo(reserva, ReservaResponse.class),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponse> update(
            @PathVariable Integer id,
            @Valid @RequestBody ReservaRequest request) {
        Reserva reserva = ModelMapperUtil.convertTo(request, Reserva.class);
        reserva.setIdreserva(id);
        return ResponseEntity.ok(
                ModelMapperUtil.convertTo(service.update(reserva), ReservaResponse.class)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}