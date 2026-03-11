package com.forohub.controller;

import com.forohub.domain.topico.Topico;
import com.forohub.dto.DatosListadoTopico;
import com.forohub.dto.DatosRegistroTopico;
import com.forohub.repository.TopicoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @PostMapping
    public ResponseEntity<Topico> registrar(@RequestBody @Valid DatosRegistroTopico datos,
                                            UriComponentsBuilder uriComponentsBuilder) {

        if (repository.findByTituloAndMensaje(datos.titulo(), datos.mensaje()).isPresent()) {
            throw new RuntimeException("Topico duplicado");
        }

        Topico topico = new Topico(
                null,
                datos.titulo(),
                datos.mensaje(),
                LocalDateTime.now(),
                "ABIERTO",
                datos.autor(),
                datos.curso()
        );

        Topico topicoGuardado = repository.save(topico);
        URI url = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topicoGuardado.getId()).toUri();

        return ResponseEntity.created(url).body(topicoGuardado);
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoTopico>> listar(
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable paginacion) {

        Page<DatosListadoTopico> page = repository.findAll(paginacion).map(DatosListadoTopico::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topico> detalle(@PathVariable Long id) {
        Topico topico = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topico> actualizar(@PathVariable Long id,
                                             @RequestBody @Valid DatosRegistroTopico datos) {

        Topico topico = repository.findById(id).orElseThrow(EntityNotFoundException::new);

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());

        return ResponseEntity.ok(repository.save(topico));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Topico topico = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        repository.delete(topico);
        return ResponseEntity.noContent().build();
    }
}