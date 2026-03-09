package com.foroHub.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.foroHub.Api.Model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    
}
