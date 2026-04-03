package com.turismo.service.impl;

import com.turismo.DTO.Respuesta.ClienteCargoResponse;
import com.turismo.Util.ModelMapperUtil;
import com.turismo.entity.ClienteCargo;
import com.turismo.repository.IClienteCargoRepository;
import com.turismo.service.IClienteCargoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;
 
@Service
@RequiredArgsConstructor

public class ClienteCargoServiceImpl implements IClienteCargoService {
	private final IClienteCargoRepository repository;
	 
    // Paginación igual que PersonServiceImpl del profesor
    @Override
    public Page<ClienteCargoResponse> page(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page, size,
                Sort.by(
                        new Sort.Order(Sort.Direction.ASC, "apellido"),
                        new Sort.Order(Sort.Direction.ASC, "nombre")
                )
        );
        Page<ClienteCargo> clientes = repository.findAll(pageable);
        return clientes.map(c -> ModelMapperUtil.convertTo(c, ClienteCargoResponse.class));
    }
 
    @Override
    public List<ClienteCargo> findAll() {
        return repository.findAll();
    }
 
    @Override
    public ClienteCargo save(ClienteCargo clienteCargo) {
        return repository.save(clienteCargo);
    }
 
    @Override
    public ClienteCargo update(ClienteCargo clienteCargo) {
        return repository.save(clienteCargo);
    }
 
    @Override
    public ClienteCargo findById(Integer id) {
        return repository.findById(id).orElseThrow();
    }
 
    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

}
