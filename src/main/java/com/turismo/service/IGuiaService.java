package com.turismo.service;

import com.turismo.DTO.response.GuiaResponse;
import com.turismo.entity.Guia;
import org.springframework.data.domain.Page;
import java.util.List;

public interface IGuiaService {
    Page<GuiaResponse> page(Integer page, Integer size);
    List<Guia> findAll();
    Guia save(Guia guia);
    Guia update(Guia guia);
    Guia findById(Integer id);
    void delete(Integer id);
}