package com.turismo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.turismo.entity.Reserva;


public interface IReservaRepository extends JpaRepository<Reserva, Integer> {

}
