package com.turismo.service;
import com.turismo.DTO.response.ToursResponse;
import com.turismo.entity.Tours;
import org.springframework.data.domain.Page;
import java.util.List;

public interface IToursService {
	Page<ToursResponse> page(Integer page, Integer size);
    List<Tours> findAll();
    Tours save(Tours tours);
    Tours update(Tours tours);
    Tours findById(Integer id);
    void delete(Integer id);

}
