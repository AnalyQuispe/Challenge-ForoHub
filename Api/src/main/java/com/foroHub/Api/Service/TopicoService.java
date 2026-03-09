package com.foroHub.Api.Service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;
import java.util.List;

import com.foroHub.Api.Model.Topico;
import com.foroHub.Api.Model.Usuario;
import com.foroHub.Api.Model.Curso;
import com.foroHub.Api.Repository.CursoRepository;
import com.foroHub.Api.Repository.TopicoRepository;
import com.foroHub.Api.Repository.UsuarioRepository;
import com.foroHub.Api.dto.DatosRegistroTopico;
import com.foroHub.Api.dto.DatosActualizarTopico;
import com.foroHub.Api.dto.DatosListarTopicos;

@Service
public class TopicoService {
    
     private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public TopicoService(TopicoRepository topicoRepository,
                         UsuarioRepository usuarioRepository,
                         CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    public Topico registrar(DatosRegistroTopico datos){

        if(topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())){
            throw new RuntimeException("El tópico ya existe");
        }

        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Topico topico = new Topico(
                datos.titulo(),
                datos.mensaje(),
                autor,
                curso
        );

        return topicoRepository.save(topico);
    }

    public List<DatosListarTopicos> listar(){
        List <DatosListarTopicos> topicos = topicoRepository.findAll().stream()
                .map(DatosListarTopicos::new).toList();
        return topicos;
    }

    public DatosListarTopicos obtenerPorId(Long id) {
        return topicoRepository.findById(id)
                .map(DatosListarTopicos::new)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
    }

    public ResponseEntity<Topico> actualizar( @PathVariable Long id, @RequestBody DatosActualizarTopico datos){

    Optional<Topico> topicoOptional = topicoRepository.findById(id);

    if(topicoOptional.isPresent()){

        Topico topico = topicoOptional.get();

        topico.actualizarDatos(datos);

        topicoRepository.save(topico);

        return ResponseEntity.ok(topico);
    }

    return ResponseEntity.notFound().build();
    }

    public void eliminar(Long id) {
        Optional<Topico> topico = topicoRepository.findById(id);

        if(topico.isPresent()){
            Topico topicoEliminar = topico.get();
            topicoEliminar.setActivo(false);
            topicoRepository.save(topicoEliminar);
            System.out.println("Tópico con ID " + id + " eliminado lógicamente.");
        }
    }
}

