package com.turismo.service;
import com.turismo.entity.Reserva;
import java.util.List;
public interface IReservaService {
	List<Reserva> findAll();
    Reserva saveTransactional(Reserva reserva);
    Reserva save(Reserva reserva);
    Reserva update(Reserva reserva);
    Reserva findById(Integer id);
    void delete(Integer id);

}
