package com.turismo.service.impl;

import com.turismo.entity.Reserva;
import com.turismo.repository.IReservaRepository;
import com.turismo.service.IReservaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
 
@Service
@RequiredArgsConstructor

public class ReservaServiceImpl implements IReservaService{
	private final IReservaRepository repository;
	 
    @Override
    public List<Reserva> findAll() {
        return repository.findAll();
    }
 
    
    @Override
    @Transactional
    public Reserva saveTransactional(Reserva reserva) {
        reserva.setFechaReserva(new Date());
        reserva.setTotalReserva(calcularTotal(reserva));
        return repository.save(reserva);
    }
 
    @Override
    public Reserva save(Reserva reserva) {
        reserva.setFechaReserva(new Date());
        reserva.setTotalReserva(calcularTotal(reserva));
        return repository.save(reserva);
    }
 
    @Override
    public Reserva update(Reserva reserva) {
        reserva.setTotalReserva(calcularTotal(reserva));
        return repository.save(reserva);
    }
 
    @Override
    public Reserva findById(Integer id) {
        return repository.findById(id).orElseThrow();
    }
 
    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
 
    // total = (adultos x precioAdulto) + (ninos x precioMenores)
    private BigDecimal calcularTotal(Reserva reserva) {
        BigDecimal totalAdultos = BigDecimal.ZERO;
        BigDecimal totalNinos   = BigDecimal.ZERO;
        if (reserva.getPrecioAdulto() != null && reserva.getCantidadAdulto() != null) {
            totalAdultos = reserva.getPrecioAdulto()
                    .multiply(BigDecimal.valueOf(reserva.getCantidadAdulto()));
        }
        if (reserva.getPrecioMenores() != null && reserva.getCantidadNino() != null) {
            totalNinos = reserva.getPrecioMenores()
                    .multiply(BigDecimal.valueOf(reserva.getCantidadNino()));
        }
        return totalAdultos.add(totalNinos);
    }
	

}
