package com.foroHub.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.foroHub.Api.Model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    
}
