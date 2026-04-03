package com.turismo.service;

import org.springframework.data.domain.Page;
import com.turismo.DTO.Respuesta.ClienteCargoResponse;
import com.turismo.entity.ClienteCargo;
import java.util.List;

public interface IClienteCargoService {
	Page<ClienteCargoResponse> page(Integer page, Integer size);
    List<ClienteCargo> findAll();
    ClienteCargo save(ClienteCargo clienteCargo);
    ClienteCargo update(ClienteCargo clienteCargo);
    ClienteCargo findById(Integer id);
    void delete(Integer id);

}
