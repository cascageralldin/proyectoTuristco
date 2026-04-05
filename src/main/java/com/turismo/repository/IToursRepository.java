package com.turismo.repository;

import com.turismo.entity.Tours;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IToursRepository extends JpaRepository<Tours, Integer> {

}
