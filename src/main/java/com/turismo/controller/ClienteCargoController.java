package com.turismo.controller;
 
import com.turismo.DTO.request.ClienteCargoRequest;
import com.turismo.DTO.response.ClienteCargoResponse;
import com.turismo.Util.ModelMapperUtil;
import com.turismo.entity.ClienteCargo;
import com.turismo.service.IClienteCargoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("api/v1/clientes")
@RequiredArgsConstructor
public class ClienteCargoController {
 
    private final IClienteCargoService service;
 
    // Paginación igual que el profesor
    @GetMapping("/page/{page}/size/{size}")
    public ResponseEntity<Page<ClienteCargoResponse>> page(
            @PathVariable Integer page,
            @PathVariable Integer size) {
        return ResponseEntity.ok(service.page(page, size));
    }
 
    @GetMapping
    public ResponseEntity<List<ClienteCargo>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<ClienteCargoResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                ModelMapperUtil.convertTo(service.findById(id), ClienteCargoResponse.class)
        );
    }
 
    @PostMapping
    public ResponseEntity<ClienteCargoResponse> save(
            @Valid @RequestBody ClienteCargoRequest request) {
        ClienteCargo cliente = service.save(
                ModelMapperUtil.convertTo(request, ClienteCargo.class)
        );
        return new ResponseEntity<>(
                ModelMapperUtil.convertTo(cliente, ClienteCargoResponse.class),
                HttpStatus.CREATED
        );
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<ClienteCargoResponse> update(
            @PathVariable Integer id,
            @Valid @RequestBody ClienteCargoRequest request) {
        ClienteCargo cliente = ModelMapperUtil.convertTo(request, ClienteCargo.class);
        cliente.setIdcliente(id);
        return ResponseEntity.ok(
                ModelMapperUtil.convertTo(service.update(cliente), ClienteCargoResponse.class)
        );
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}