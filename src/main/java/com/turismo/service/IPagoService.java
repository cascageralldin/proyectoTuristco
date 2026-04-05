package com.turismo.service;

import com.turismo.entity.Pago;
import java.util.List;

public interface IPagoService {
    List<Pago> findAll();
    Pago save(Pago pago);
    Pago update(Pago pago);
    Pago findById(Integer id);
    void delete(Integer id);
}