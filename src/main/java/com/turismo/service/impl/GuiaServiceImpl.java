package com.turismo.service.impl;

import com.turismo.DTO.response.GuiaResponse;
import com.turismo.Util.ModelMapperUtil;
import com.turismo.entity.Guia;
import com.turismo.repository.IGuiaRepository;
import com.turismo.service.IGuiaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GuiaServiceImpl implements IGuiaService {

    private final IGuiaRepository repository;

    @Override
    public Page<GuiaResponse> page(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(
                        new Sort.Order(Sort.Direction.ASC, "apellidoGuia"),
                        new Sort.Order(Sort.Direction.ASC, "nombreGuia")
                ));
        Page<Guia> guias = repository.findAll(pageable);
        return guias.map(g -> ModelMapperUtil.convertTo(g, GuiaResponse.class));
    }

    @Override
    public List<Guia> findAll() {
        return repository.findAll();
    }

    @Override
    public Guia save(Guia guia) {
        return repository.save(guia);
    }

    @Override
    public Guia update(Guia guia) {
        return repository.save(guia);
    }

    @Override
    public Guia findById(Integer id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}