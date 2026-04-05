package com.turismo.service;

import com.turismo.entity.ToursGuia;
import java.util.List;

public interface IToursGuiaService {
    List<ToursGuia> findAll();
    ToursGuia save(ToursGuia toursGuia);
    ToursGuia update(ToursGuia toursGuia);
    ToursGuia findById(Integer id);
    void delete(Integer id);
}