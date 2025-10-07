package com.franquicias.Repository;


import com.franquicias.Model.Franquicia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface FranquiciaRepository extends JpaRepository<Franquicia, Long> {}





