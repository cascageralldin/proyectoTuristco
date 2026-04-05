package com.turismo.service.impl;

import com.turismo.entity.ToursGuia;
import com.turismo.repository.IToursGuiaRepository;
import com.turismo.service.IToursGuiaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ToursGuiaServiceImpl implements IToursGuiaService {

    private final IToursGuiaRepository repository;

    @Override
    public List<ToursGuia> findAll() {
        return repository.findAll();
    }

    @Override
    public ToursGuia save(ToursGuia toursGuia) {
        return repository.save(toursGuia);
    }

    @Override
    public ToursGuia update(ToursGuia toursGuia) {
        return repository.save(toursGuia);
    }

    @Override
    public ToursGuia findById(Integer id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}