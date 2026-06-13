package com.example.mediacloudbackend.dto;

import com.example.mediacloudbackend.model.Recurso;

public class RecursoResponseDTO {

    private Long id;
    private String titulo;
    private String descripcion;
    private String tipo;
    private String nombreArchivo;
    private Long tamano;
    private String fechaSubida;
    private Long usuarioId;
    private String usuarioNombre;
    private String url;

    public RecursoResponseDTO(Recurso recurso) {
        this.id = recurso.getId();
        this.titulo = recurso.getTitulo();
        this.descripcion = recurso.getDescripcion();
        this.tipo = recurso.getTipo();
        this.nombreArchivo = recurso.getNombreArchivo();
        this.tamano = recurso.getTamano();
        this.fechaSubida = recurso.getFechaSubida() != null
                ? recurso.getFechaSubida().toString()
                : null;

        if (recurso.getUsuario() != null) {
            this.usuarioId = recurso.getUsuario().getId();
            this.usuarioNombre = recurso.getUsuario().getNombre();
        }

        this.url = "/api/recursos/" + recurso.getId() + "/archivo";
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public Long getTamano() {
        return tamano;
    }

    public String getFechaSubida() {
        return fechaSubida;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getUsuarioNombre() {
        return usuarioNombre;
    }

    public String getUrl() {
        return url;
    }
}