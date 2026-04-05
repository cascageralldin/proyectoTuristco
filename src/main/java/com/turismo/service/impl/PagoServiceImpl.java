package com.turismo.service.impl;

import com.turismo.entity.Pago;
import com.turismo.repository.IPagoRepository;
import com.turismo.service.IPagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoServiceImpl implements IPagoService {

    private final IPagoRepository repository;

    @Override
    public List<Pago> findAll() {
        return repository.findAll();
    }

    @Override
    public Pago save(Pago pago) {
        return repository.save(pago);
    }

    @Override
    public Pago update(Pago pago) {
        return repository.save(pago);
    }

    @Override
    public Pago findById(Integer id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}