package com.foroHub.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.foroHub.Api.Model.Topico;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    
    
}
