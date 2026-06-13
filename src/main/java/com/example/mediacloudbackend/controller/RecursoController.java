package com.example.mediacloudbackend.controller;

import com.example.mediacloudbackend.dto.RecursoResponseDTO;
import com.example.mediacloudbackend.model.Recurso;
import com.example.mediacloudbackend.model.Usuario;
import com.example.mediacloudbackend.repository.RecursoRepository;
import com.example.mediacloudbackend.repository.UsuarioRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/recursos")
@CrossOrigin(origins = "*")
public class RecursoController {

    private final RecursoRepository recursoRepository;
    private final UsuarioRepository usuarioRepository;

    public RecursoController(
            RecursoRepository recursoRepository,
            UsuarioRepository usuarioRepository
    ) {
        this.recursoRepository = recursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<RecursoResponseDTO> listarRecursos() {
        return recursoRepository.findAll()
                .stream()
                .map(RecursoResponseDTO::new)
                .toList();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public RecursoResponseDTO subirRecurso(
            @RequestParam("titulo") String titulo,
            @RequestParam("descripcion") String descripcion,
            @RequestParam("tipo") String tipo,
            @RequestParam("usuarioId") Long usuarioId,
            @RequestParam("archivo") MultipartFile archivo
    ) throws Exception {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Recurso recurso = new Recurso();
        recurso.setTitulo(titulo);
        recurso.setDescripcion(descripcion);
        recurso.setTipo(tipo);
        recurso.setUsuario(usuario);
        recurso.setNombreArchivo(archivo.getOriginalFilename());
        recurso.setTipoContenido(archivo.getContentType());
        recurso.setTamano(archivo.getSize());
        recurso.setArchivo(archivo.getBytes());

        Recurso recursoGuardado = recursoRepository.save(recurso);

        return new RecursoResponseDTO(recursoGuardado);
    }

    @GetMapping("/{id}/archivo")
    public ResponseEntity<byte[]> descargarArchivo(@PathVariable Long id) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recurso no encontrado"));

        String tipoContenido = recurso.getTipoContenido() != null
                ? recurso.getTipoContenido()
                : "application/octet-stream";

        String nombreArchivo = recurso.getNombreArchivo() != null
                ? recurso.getNombreArchivo()
                : "archivo";

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(tipoContenido))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + nombreArchivo + "\""
                )
                .body(recurso.getArchivo());
    }

    @DeleteMapping("/{id}")
    public void eliminarRecurso(@PathVariable Long id) {
        recursoRepository.deleteById(id);
    }
}