package com.turismo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.turismo.entity.Guia;

public interface IGuiaRepository extends JpaRepository<Guia, Integer> {

}
