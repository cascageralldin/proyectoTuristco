package com.turismo.service.impl;

import com.turismo.DTO.response.ToursResponse;
import com.turismo.Util.ModelMapperUtil;
import com.turismo.entity.Tours;
import com.turismo.repository.IToursRepository;
import com.turismo.service.IToursService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor

public class ToursServiceImpl implements IToursService {
	private final IToursRepository repository;
	 
    @Override
    public Page<ToursResponse> page(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(
                        new Sort.Order(Sort.Direction.ASC, "nombreTours"),
                        new Sort.Order(Sort.Direction.ASC, "fechaTours")
                ));
        Page<Tours> tours = repository.findAll(pageable);
        return tours.map(t -> ModelMapperUtil.convertTo(t, ToursResponse.class));
    }
 
    @Override
    public List<Tours> findAll() {
        return repository.findAll();
    }
 
    @Override
    public Tours save(Tours tours) {
        return repository.save(tours);
    }
 
    @Override
    public Tours update(Tours tours) {
        return repository.save(tours);
    }
 
    @Override
    public Tours findById(Integer id) {
        return repository.findById(id).orElseThrow();
    }
 
    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

}
