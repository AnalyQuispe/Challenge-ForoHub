package com.foroHub.Api.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.transaction.annotation.Transactional;

import com.foroHub.Api.Model.Topico;
import com.foroHub.Api.Service.TopicoService;
import com.foroHub.Api.dto.DatosRegistroTopico;
import com.foroHub.Api.dto.DatosActualizarTopico;
import com.foroHub.Api.dto.DatosListarTopicos;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {
    
    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    //Registrar un nuevo tópico
    @PostMapping
    public Topico registrar(@RequestBody @Valid DatosRegistroTopico datos){
        return topicoService.registrar(datos);
    }

    //Listar todos los tópicos "aun falta modificar los datos que se muestran en el service"
    @GetMapping
    public List<DatosListarTopicos> listar(){
        return topicoService.listar();
    }

    //Detalla un tópico por su ID falta probar
    @GetMapping("/{id}")
    public DatosListarTopicos obtenerPorId(@PathVariable Long id) {
        return topicoService.obtenerPorId(id);
    }

    //Actualizacion de un tópico
    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<Topico> actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        return topicoService.actualizar(id, datos);
    }

    //Eliminación lógica de un tópico
    @Transactional
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        topicoService.eliminar(id);
    }
}
